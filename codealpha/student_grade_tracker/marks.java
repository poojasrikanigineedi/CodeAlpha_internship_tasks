import java.util.*;
class Student
{
    public static char studentGrade(int m)
    {
        if(m>90)
            return 'S';
        else if(m>80)
            return 'A';
        else if(m>70)
            return 'B';
        else if(m>60)
            return 'C';
        else if(m>50)
            return 'D';
        else if(m>40)
            return 'E';
        else
            return 'F';
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        String name[] = new String[n];
        int marks[] = new int[n];
        System.out.println("Enter students names and marks: ");
        for(int i=0;i<n;i++)
        {
            System.out.print("Student "+(i+1)+" : ");
            name[i] = sc.next();
            System.out.print("Marks: ");
            marks[i] = sc.nextInt();
        }
        System.out.println("----------------Student Report-----------------");
        System.out.print("\n");
        for(int i=0;i<n;i++)
        {
            System.out.print("Student "+(i+1)+" : "+name[i]+"  ");
            System.out.print("Marks: "+marks[i]+"  ");
            System.out.println("Grade: "+studentGrade(marks[i]));
        }
        float sum = 0;
        int min=101,max=0;
        for(int j=0;j<n;j++)
        {
            sum = sum + marks[j];
        }
        float avg = sum/n;
        for(int i=0;i<n;i++)
        {
            max = Math.max(max,marks[i]);
            min = Math.min(min,marks[i]);
        }
        System.out.println("Average Marks: "+avg);
        System.out.println("Maximum Marks: "+max);
        System.out.println("Minimum Marks: "+min);
        sc.close();
    }
}