import java.util.Scanner;

public class AIchatbot {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("       WELCOME TO AI CHATBOT");
        System.out.println("================================");

        System.out.println("Bot: Hello! I am your AI Chatbot.");
        System.out.println("Bot: You can ask me simple questions.");
        System.out.println("Bot: Type 'bye' to exit.");

        while (true) {

            System.out.print("\nYou: ");
            String message = sc.nextLine();

            message = message.toLowerCase();

            if (message.contains("hello") || message.contains("hi")) {
                System.out.println("Bot: Hello! How can I help you?");
            }
            else if (message.contains("your name")) {
                System.out.println("Bot: My name is AI Chatbot.");
            }
            else if (message.contains("how are you")) {
                System.out.println("Bot: I am fine! Thank you for asking.");
            }
            else if (message.contains("java")) {
                System.out.println("Bot: Java is a popular programming language.");
            }
            else if (message.contains("college")) {
                System.out.println("Bot: College is a place to learn and grow.");
            }
            else if (message.contains("thank")) {
                System.out.println("Bot: You're welcome!");
            }
            else if (message.contains("bye")) {
                System.out.println("Bot: Goodbye! Have a nice day.");
                break;
            }
            else {
                System.out.println("Bot: Sorry, I don't understand that question.");
            }
        }

        sc.close();
    }
}