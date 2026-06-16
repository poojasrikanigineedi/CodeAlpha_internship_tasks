import java.util.*;
class Stock
{
    public static void buy_stock(String s1,int q1,int am[])
    {
        int amount = 1,count = 0;
        System.out.println("Stock purchased successfully\n");
        if(s1.equals("APPLE"))
        {
            amount = 180*q1;
            am[count] = amount;
            count = count+1;
        }
        else if(s1.equals("TESLA"))
        {
            amount = 250*q1;
            am[count] = amount;
            count = count+1;
        }
        else if(s1.equals("GOOGLE"))
        {
            amount = 300*q1;
            am[count] = amount;
            count = count+1;
        }
        else
        {
            amount = 220*q1;
            am[count] = amount;
            count = count+1;
        }
        System.out.println("Bought:\n"+s1+" - "+q1+" shares");
        System.out.println("Total Cost: $"+amount+"\n");

    }
    public static void sell_stock(String s2,int q2,String a[],int b[],int am[])
    {
        if((Arrays.asList(a).contains(s2))&&(b[Arrays.asList(a).indexOf(s2)]>=q2))
        {
            System.out.println("Stock sold successfully!");
            System.out.println(s2+" - "+q2+" shares\n");
            am[Arrays.asList(a).indexOf(s2)] = am[Arrays.asList(a).indexOf(s2)]-(am[Arrays.asList(a).indexOf(s2)]/b[Arrays.asList(a).indexOf(s2)]*q2);
            b[Arrays.asList(a).indexOf(s2)] = b[Arrays.asList(a).indexOf(s2)]-q2;
        }
        else
            System.out.println("Stock not available\n");
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int total = 10000;
        System.out.println("Total Amount: "+total+"\n");
        System.out.println("---------Market Data---------");
        System.out.println("s.no\tSymbol\tName \tShare Price");
        System.out.println(" 1. \tAPPLE\tApple\t   $180");
        System.out.println(" 2. \tTESLA\tTesla\t   $250");
        System.out.println(" 3. \tGOOGLE\tGoogle\t   $300");
        System.out.println(" 4. \tMICRO\tMicrosoft  $220");
        System.out.print("\n");
        int choice;
        String symbol[] = new String[5];
        int quantity[] = new int[5];
        int amount[] = new int[5];
        int count = 0;
        int sharevalue = 0;
        String history[] = new String[10];
        int hcount = 0;

        do{
            System.out.println("\n----------Menu-----------");
            System.out.print("1.Buy Stock\n2.Sell Stock\n3.View Portfolio\n4.View Transaction History\n5.Exit\n\n");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            System.out.print("\n");
            switch (choice) {
                case 1:
                    System.out.println("--------Stock Buying--------");
                    System.out.print("Enter Stock Symbol: ");
                    String symbol1 = sc.next();
                    symbol[count] = symbol1;
                    System.out.print("Enter quantity: ");
                    int quantity1 = sc.nextInt();
                    quantity[count] = quantity1;
                    System.out.print("\n");
                    count = count+1;
                    buy_stock(symbol1,quantity1,amount);
                    history[hcount] = "BUY - " + symbol1 + " - " + quantity1 + " shares";
                    hcount++;
                    break;
                case 2:
                    System.out.println("---------Stock Selling---------");
                    System.out.print("Enter Stock Symbol: ");
                    String symbol2 = sc.next();
                    System.out.print("Enter quantity to sell: ");
                    int quantity2 = sc.nextInt();
                    System.out.print("\n");
                    sell_stock(symbol2,quantity2,symbol,quantity,amount);
                    history[hcount] = "SELL - " + symbol2 + " - " + quantity2 + " shares";
                    hcount++;
                    break;
                case 3:
                    System.out.println("-----------User Portfolio-----------");
                    System.out.println("Owned stocks: ");
                    sharevalue = 0;
                    for(int i=0;i<count;i++)
                    {
                        if(symbol[i] != null && quantity[i]>0)
                        {
                            System.out.println(symbol[i]+" - "+quantity[i]+" shares");
                            sharevalue = sharevalue+amount[i];
                        }
                    }
                    System.out.println("Portfolio Value: "+sharevalue);
                    System.out.println("Available balance: $"+(total-sharevalue)+"\n");
                    break;
                case 4:
                    System.out.println("---------Transaction History---------");
                    for(int i = 0; i < hcount; i++)
                    {
                        System.out.println((i+1) + ". " + history[i]);
                    }
                    break;
                case 5:
                    System.out.println("Exiting program...\n");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }while(choice!=5);
        sc.close();
    }
}
