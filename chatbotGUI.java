import javax.swing.*;
import java.awt.*;

public class ChatbotGUI extends JFrame {

    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;

    public ChatbotGUI() {

        setTitle("AI Chatbot");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(5, 5));

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 15));

        JScrollPane scrollPane = new JScrollPane(chatArea);
        add(scrollPane, BorderLayout.CENTER);

        inputField = new JTextField(25);
        inputField.setFont(new Font("Arial", Font.PLAIN, 15));
        inputField.setPreferredSize(new Dimension(350, 40));

        sendButton = new JButton("Send");
        sendButton.setPreferredSize(new Dimension(80, 40));

        JPanel inputPanel = new JPanel(new BorderLayout(5, 5));
        inputPanel.add(inputField, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);

        inputPanel.setPreferredSize(new Dimension(500, 55));
        add(inputPanel, BorderLayout.SOUTH);

        chatArea.append("AI Chatbot: Hello! Ask me a question.\n\n");

        sendButton.addActionListener(e -> sendMessage());
        inputField.addActionListener(e -> sendMessage());

        setLocationRelativeTo(null);
        setVisible(true);

        inputField.requestFocus();
    }

    private void sendMessage() {

        String message = inputField.getText().trim();

        if (message.isEmpty()) {
            return;
        }

        chatArea.append("You: " + message + "\n");

        String response = getResponse(message);

        chatArea.append("AI Chatbot: " + response + "\n\n");

        inputField.setText("");

        if (message.toLowerCase().matches(".\\b(bye|goodbye)\\b.")) {
            chatArea.append("Chat ended. Thank you!\n");
            inputField.setEditable(false);
            sendButton.setEnabled(false);
        }
    }

    public static String getResponse(String message) {

        // Basic text preprocessing
        message = message.toLowerCase().trim();
        message = message.replaceAll("[^a-z0-9\\s]", " ");
        message = message.replaceAll("\\s+", " ").trim();

        String words = " " + message + " ";

        if (words.contains(" hello ") || words.contains(" hi ")
                || words.contains(" hey ")) {
            return "Hello! How can I help you?";
        }

        else if (message.contains("your name")) {
            return "My name is AI Chatbot.";
        }

        else if (message.contains("how are you")) {
            return "I am fine! Thank you for asking.";
        }
        else if (message.equals("what is ai")
        || message.equals("ai")
        || message.contains("artificial intelligence")
        || message.contains("explain ai")
        || message.contains("about ai")) {

    return "Artificial Intelligence (AI) is a technology "
            + "that enables computers to perform tasks that "
            + "normally require human intelligence.";
}

        

        else if (message.contains("machine learning")) {
            return "Machine learning allows computers to learn from "
                    + "data and improve their performance without "
                    + "being explicitly programmed for every task.";
        }

        else if (words.contains(" nlp ")
                || message.contains("natural language processing")) {
            return "Natural Language Processing (NLP) helps computers "
                    + "understand, interpret and respond to human language.";
        }

        else if (message.contains("python")) {
            return "Python is a simple, high-level programming language.";
        }

        else if (message.contains("java")) {
            return "Java is a popular object-oriented programming language.";
        }

        else if (message.contains("html")) {
            return "HTML is used to create the structure of web pages.";
        }

        else if (message.contains("css")) {
            return "CSS is used to style web pages.";
        }

        else if (message.contains("computer")) {
            return "A computer is an electronic device that processes data.";
        }

        else if (message.contains("internet")) {
            return "The internet connects computers and devices worldwide.";
        }

        else if (message.contains("programming")) {
            return "Programming means writing instructions for computers.";
        }

        else if (message.contains("algorithm")) {
            return "An algorithm is a step-by-step procedure to solve a problem.";
        }

        else if (message.contains("database")) {
            return "A database is an organized collection of information.";
        }

        else if (message.contains("software")) {
            return "Software is a set of programs that perform tasks.";
        }

        else if (message.contains("hardware")) {
            return "Hardware refers to the physical parts of a computer.";
        }

        else if (message.contains("operating system")) {
            return "An operating system manages computer hardware and software.";
        }

        else if (message.contains("thank")) {
            return "You are welcome! Happy to help.";
        }

        else if (words.contains(" bye ") || words.contains(" goodbye ")) {
            return "Goodbye! Have a nice day.";
        }

        else {
            return "Sorry, I don't understand that question. "
                    + "Please ask me something about AI, Java, Python or technology.";
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new ChatbotGUI();
        });
    }
}