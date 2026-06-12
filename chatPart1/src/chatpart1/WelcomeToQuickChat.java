package chatpart1;

import java.util.ArrayList;
import java.util.Scanner;

public class WelcomeToQuickChat {

    public static void startChat() {
        Scanner input = new Scanner(System.in);
        int choice = 0;

        // Load stored messages from JSON file when app starts
        JsonReader.loadStoredMessages("src/chatpart1/messages.json");

        System.out.println("Welcome to QuickChat.");

        while (choice != 4) {
            System.out.println("\n===== QUICK CHAT =====");
            System.out.println("1. Send Messages");
            System.out.println("2. Show recently sent messages");
            System.out.println("3. Stored Messages");
            System.out.println("4. Quit");
            System.out.print("Choose option: ");

            try {
                choice = Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                choice = 0;
            }

            switch (choice) {

                case 1:
                    System.out.print("\nHow many messages do you want to send: ");
                    int numMessages = 0;
                    try {
                        numMessages = Integer.parseInt(input.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number format.");
                        break;
                    }
                    for (int i = 0; i < numMessages; i++) {
                        System.out.println("\n===== MESSAGE " + (i + 1) + " =====");
                        System.out.print("Enter recipient number: ");
                        String recipient = input.nextLine();
                        System.out.print("Enter your message: ");
                        String content = input.nextLine();
                        System.out.print("Enter flag (Sent/Stored/Disregard): ");
                        String flag = input.nextLine();

                        Message message = new Message(i + 1, recipient, content, flag);
                        String result = message.sendMessage();
                        System.out.println(result);

                        System.out.println("\n--- Message Details ---");
                        System.out.println("Message ID: "   + message.getMessageId());
                        System.out.println("Message Hash: " + message.getMessageHash());
                        System.out.println("Recipient: "    + message.getRecipient());
                        System.out.println("Message: "      + message.getContent());
                    }
                    // Save stored messages to JSON after sending
                    JsonReader.saveStoredMessages("src/chatpart1/messages.json");
                    System.out.println("\nTotal messages sent: " + Message.returnTotalMessages());
                    break;

                case 2:
                    ArrayList<Message> recent = Message.getSentMessages();
                    if (recent.isEmpty()) {
                        System.out.println("\nNo messages sent yet.");
                    } else {
                        System.out.println("\n===== RECENTLY SENT MESSAGES =====");
                        for (Message m : recent) {
                            System.out.println("ID: "      + m.getMessageId()
                                + " | To: "      + m.getRecipient()
                                + " | Message: " + m.getContent());
                        }
                    }
                    break;

                case 3:
                    StoredMessagesMenu smm = new StoredMessagesMenu();
                    System.out.println("\n--- Stored Messages Menu ---");
                    System.out.println("a. Display all stored messages");
                    System.out.println("b. Longest message");
                    System.out.println("c. Search by message ID");
                    System.out.println("d. Search by recipient");
                    System.out.println("e. Delete by hash");
                    System.out.println("f. Display report");
                    System.out.print("Choose: ");
                    String sub = input.nextLine();

                    switch (sub.toLowerCase()) {
                        case "a":
                            System.out.println(smm.displayStoredMessages());
                            break;
                        case "b":
                            System.out.println(smm.longestMessage());
                            break;
                        case "c":
                            System.out.print("Enter message ID: ");
                            int searchId = Integer.parseInt(input.nextLine());
                            System.out.println(smm.searchByMessageId(searchId));
                            break;
                        case "d":
                            System.out.print("Enter recipient number: ");
                            System.out.println(smm.searchByRecipient(input.nextLine()));
                            break;
                        case "e":
                            System.out.print("Enter message hash: ");
                            System.out.println(smm.deleteMessage(input.nextLine()));
                            break;
                        case "f":
                            System.out.println(smm.displayReport());
                            break;
                        default:
                            System.out.println("Invalid option.");
                    }
                    break;

                case 4:
                    System.out.println("\nThank you for using QuickChat.");
                    break;

                default:
                    System.out.println("\nInvalid option.");
            }
        }
    }
}