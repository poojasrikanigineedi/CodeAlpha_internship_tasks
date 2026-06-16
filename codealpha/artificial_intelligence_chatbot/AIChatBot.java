import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AIChatBot extends JFrame {

    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;

    public AIChatBot() {

        setTitle("Java AI ChatBot");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 15));

        JScrollPane scrollPane = new JScrollPane(chatArea);

        inputField = new JTextField();
        sendButton = new JButton("Send");

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(inputField, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);

        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        chatArea.append("Bot: Hello! I am a Java & OOP ChatBot.\n");
        chatArea.append("Bot: Ask me questions about Java and OOP concepts.\n\n");

        sendButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                sendMessage();
            }
        });

        inputField.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                sendMessage();
            }
        });

        setVisible(true);
    }

    private void sendMessage() {

        String userMessage = inputField.getText().trim();

        if (userMessage.isEmpty()) {
            return;
        }

        chatArea.append("You: " + userMessage + "\n");

        String response = getResponse(userMessage);

        chatArea.append("Bot: " + response + "\n\n");

        inputField.setText("");
    }

private String getResponse(String msg) {

    msg = msg.toLowerCase()
             .trim()
             .replace("?", "")
             .replace(".", "")
             .replace(",", "");

    if (msg.contains("hello") || msg.contains("hi") || msg.contains("hey")) {
        return "Hello! Ask me any Java or OOP question.";
    }

    else if (msg.contains("who developed java")) {
        return "Java was developed by Sun Microsystems and is now maintained by Oracle.";
    }

    else if (msg.contains("features of java")) {
        return "Java features include Platform Independence, OOP, Security, Robustness, Multithreading, and Portability.";
    }

    else if (msg.contains("core") && msg.contains("oop")) {
        return "The core concepts of OOP are Encapsulation, Inheritance, Polymorphism, and Abstraction.";
    }

    else if (msg.contains("oop")) {
        return "OOP stands for Object-Oriented Programming. It is based on classes and objects.";
    }

    else if (msg.contains("what is inheritance")) {
        return "Inheritance allows a child class to acquire properties and methods of a parent class.";
    }

    else if (msg.contains("what is polymorphism")) {
        return "Polymorphism allows one interface to be used for multiple forms of behavior.";
    }

    else if (msg.contains("what is encapsulation")) {
        return "Encapsulation is the process of wrapping data and methods together into a single unit.";
    }

    else if (msg.contains("what is abstraction")) {
        return "Abstraction hides implementation details and shows only essential information.";
    }

    else if (msg.contains("what is class")) {
        return "A class is a blueprint used to create objects.";
    }

    else if (msg.contains("what is object")) {
        return "An object is an instance of a class.";
    }

    else if (msg.contains("what is constructor")) {
        return "A constructor is a special method that initializes objects when they are created.";
    }

    else if (msg.contains("what is interface")) {
        return "An interface is a blueprint that contains abstract methods and constants.";
    }

    else if (msg.contains("what is exception")) {
        return "Exception handling is used to manage runtime errors using try, catch, finally, throw, and throws.";
    }

    else if (msg.contains("what is jvm")) {
        return "JVM stands for Java Virtual Machine. It executes Java bytecode.";
    }

    else if (msg.contains("what is jdk")) {
        return "JDK stands for Java Development Kit. It contains tools required to develop Java applications.";
    }

    else if (msg.contains("what is jre")) {
        return "JRE stands for Java Runtime Environment. It provides libraries and JVM to run Java programs.";
    }

    else if (msg.contains("what is array")) {
        return "An array is a collection of elements of the same data type stored in contiguous memory locations.";
    }

    else if (msg.contains("what is string")) {
        return "A String is a sequence of characters enclosed within double quotes.";
    }

    else if (msg.contains("what is package")) {
        return "A package is a collection of related classes and interfaces used to organize Java code.";
    }

    else if (msg.contains("this keyword") || msg.equals("this")) {
        return "The 'this' keyword refers to the current object of a class.";
    }

    else if (msg.contains("super keyword") || msg.equals("super")) {
        return "The 'super' keyword refers to the immediate parent class object.";
    }

    else if (msg.contains("access modifier")) {
        return "Java access modifiers are public, private, protected, and default.";
    }

    else if (msg.contains("multithreading")) {
        return "Multithreading allows multiple threads to execute concurrently within a program.";
    }

    else if (msg.contains("garbage collection")) {
        return "Garbage Collection automatically removes unused objects from memory.";
    }

    else if (msg.contains("platform independent")) {
        return "Java is platform independent because Java code runs on the JVM on any operating system.";
    }

    else if (msg.contains("overloading")) {
        return "Method overloading means creating multiple methods with the same name but different parameters.";
    }

    else if (msg.contains("overriding")) {
        return "Method overriding allows a subclass to provide its own implementation of a parent class method.";
    }

    else if (msg.contains("java")) {
        return "Java is a high-level, object-oriented, platform-independent programming language.";
    }

    else if (msg.contains("class")) {
        return "A class is a blueprint used to create objects.";
    }

    else if (msg.contains("object")) {
        return "An object is an instance of a class.";
    }

    else if (msg.contains("inheritance")) {
        return "Inheritance allows a child class to acquire properties and methods of a parent class.";
    }

    else if (msg.contains("polymorphism")) {
        return "Polymorphism allows one interface to be used for multiple forms of behavior.";
    }

    else if (msg.contains("encapsulation")) {
        return "Encapsulation is the process of wrapping data and methods together into a single unit.";
    }

    else if (msg.contains("abstraction")) {
        return "Abstraction hides implementation details and shows only essential information.";
    }

    else if (msg.contains("bye")) {
        return "Goodbye! Happy Learning Java.";
    }

    else {
        return "Sorry, I don't understand that question. Please ask about Java or OOP concepts.";
    }
}

    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new AIChatBot();
            }
        });
    }
}