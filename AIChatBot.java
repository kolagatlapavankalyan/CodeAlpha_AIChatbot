package codealpha.aichatbot;
import java.util.*;   // for Scanner and Date
import java.io.*;     // for FileWriter and IOException

public class AIChatBot {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            // Create or open a file named chatlog.txt
            FileWriter chatLog = new FileWriter("chatlog.txt", true); // true = keep old chats too

            System.out.println("🤖 Hello! I'm ChatBot Alpha. Type 'bye' to exit.");
            System.out.println("-----------------------------------------");

            while (true) {
                System.out.print("You: ");
                String userInput = scanner.nextLine();
                String lowerInput = userInput.toLowerCase();

                // Save what user typed
                chatLog.write("You: " + userInput + "\n");

                String response = "";

                // Exit condition
                if (lowerInput.contains("bye")) {
                    response = "Goodbye! Have a great day! 👋";
                    chatLog.write("ChatBot: " + response + "\n");
                    System.out.println("ChatBot: " + response);
                    break;
                }

                // Responses
                else if (lowerInput.contains("hi") || lowerInput.contains("hello")) {
                    response = "Hello there! How can I help you today?";
                }
                else if (lowerInput.contains("how are you")) {
                    response = "I'm just a program, but I'm feeling great! 😊";
                }
                else if (lowerInput.contains("name")) {
                    response = "My name is ChatBot Alpha, your Java friend!";
                }
                else if (lowerInput.contains("time")) {
                    response = "The current time is " + new Date();
                }
                else if (lowerInput.contains("weather")) {
                    response = "I can't check live weather yet, but I hope it's sunny! ☀️";
                }
                else if (lowerInput.contains("help")) {
                    response = "You can ask me about my name, time, or just say hi!";
                }
                else {
                    response = "I'm not sure I understand. Try asking something else!";
                }

                // Display and save chatbot’s reply
                System.out.println("ChatBot: " + response);
                chatLog.write("ChatBot: " + response + "\n");
            }

            // Close file and scanner
            chatLog.close();
            scanner.close();

            System.out.println("\n💾 Chat saved successfully in chatlog.txt");

        } catch (IOException e) {
            System.out.println("❌ Error saving chat: " + e.getMessage());
        }
    }
}