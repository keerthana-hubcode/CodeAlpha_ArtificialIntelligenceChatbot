
import java.util.Scanner;
import java.util.HashMap;

public class Chatbot {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Store questions and answers
        HashMap<String, String> responses = new HashMap<>();

        // Greeting responses
        responses.put("hello",
                "Hello! Welcome to Java Chatbot. How can I help you?");

        responses.put("hi",
                "Hi! Nice to meet you. What would you like to know?");

        responses.put("good morning",
                "Good morning! Have a wonderful day.");

        responses.put("how are you",
                "I am fine! Thank you for asking.");

        // Programming questions
        responses.put("what is java",
                "Java is a high-level, object-oriented programming language.");

        responses.put("what is python",
                "Python is a popular, easy-to-learn programming language.");

        responses.put("what is sql",
                "SQL stands for Structured Query Language. It is used to manage databases.");

        responses.put("what is oop",
                "OOP stands for Object-Oriented Programming. It uses classes and objects.");

        responses.put("what is html",
                "HTML stands for HyperText Markup Language. It structures web pages.");

        responses.put("what is css",
                "CSS stands for Cascading Style Sheets. It styles web pages.");

        responses.put("what is array",
                "An array is a collection of elements of the same data type.");

        responses.put("what is database",
                "A database is an organized collection of data.");

        responses.put("what is machine learning",
                "Machine Learning allows computers to learn patterns from data.");

        // General questions
        responses.put("your name",
                "I am Java Chatbot, your virtual assistant.");

        responses.put("who created you",
                "I was created using Java programming.");

        responses.put("what can you do",
                "I can answer basic questions about programming and general topics.");

        responses.put("thank you",
                "You're welcome! Happy to help you.");

        // Welcome message
        System.out.println("======================================");
        System.out.println("       ARTIFICIAL INTELLIGENCE");
        System.out.println("              CHATBOT");
        System.out.println("======================================");

        System.out.println("Bot: Hello! Welcome to Java Chatbot.");
        System.out.println("Bot: Ask me questions about programming.");
        System.out.println("Bot: Type 'bye' to exit.");
        System.out.println("--------------------------------------");

        // Conversation loop
        while (true) {

            System.out.print("\nYou: ");

            String input = sc.nextLine().toLowerCase().trim();

            // Exit condition
            if (input.equals("bye") ||
                    input.equals("exit") ||
                    input.equals("quit")) {

                System.out.println("Bot: Goodbye! Have a nice day.");
                break;
            }

            // Find matching response
            String answer = responses.get(input);

            if (answer != null) {

                System.out.println("Bot: " + answer);

            } else {

                // Check partial keyword matches
                boolean found = false;

                for (String question : responses.keySet()) {

                    if (input.contains(question) ||
                            question.contains(input)) {

                        System.out.println(
                                "Bot: " + responses.get(question));

                        found = true;
                        break;
                    }
                }

                if (!found) {

                    System.out.println(
                            "Bot: Sorry, I don't understand that question.");

                    System.out.println(
                            "Bot: Please ask me something about programming.");
                }
            }
        }

        System.out.println("--------------------------------------");
        System.out.println("Chat session ended.");

        sc.close();
    }
}
