package chatpart1;

import java.util.ArrayList;

public class StoredMessagesMenu {

    // a. Show all stored messages
    public String displayStoredMessages() {
        ArrayList<Message> stored = Message.getStoredMessages();
        if (stored.isEmpty()) return "No stored messages.";

        StringBuilder sb = new StringBuilder();
        for (Message m : stored) {
            sb.append("Recipient: ").append(m.getRecipient())
              .append(" | Message: ").append(m.getContent()).append("\n");
        }
        return sb.toString().trim();
    }

    // b. Find and return the longest message from ALL messages
    public String longestMessage() {
        ArrayList<Message> all = new ArrayList<>();
        all.addAll(Message.getSentMessages());
        all.addAll(Message.getStoredMessages());

        if (all.isEmpty()) return "No messages found.";

        Message longest = all.get(0);
        for (Message m : all) {
            if (m.getContent().length() > longest.getContent().length()) {
                longest = m;
            }
        }
        return longest.getContent();
    }

    // c. Search by message ID across sent and stored
    public String searchByMessageId(int id) {
        ArrayList<Message> all = new ArrayList<>();
        all.addAll(Message.getSentMessages());
        all.addAll(Message.getStoredMessages());

        for (Message m : all) {
            if (m.getMessageId() == id) {
                return "Recipient: " + m.getRecipient()
                     + "\nMessage: "  + m.getContent();
            }
        }
        return "Message ID not found.";
    }

    // d. Search by recipient number across sent and stored
    public String searchByRecipient(String recipient) {
        ArrayList<Message> all = new ArrayList<>();
        all.addAll(Message.getSentMessages());
        all.addAll(Message.getStoredMessages());

        StringBuilder sb = new StringBuilder();
        for (Message m : all) {
            if (m.getRecipient().equals(recipient)) {
                sb.append(m.getContent()).append("\n");
            }
        }
        return sb.length() == 0
            ? "No messages found for that recipient."
            : sb.toString().trim();
    }

    // e. Delete a message using its hash
    public String deleteMessage(String hash) {
        ArrayList<Message> all = new ArrayList<>();
        all.addAll(Message.getSentMessages());
        all.addAll(Message.getStoredMessages());

        for (Message m : all) {
            if (m.getMessageHash().equals(hash)) {
                String content = m.getContent();
                Message.getSentMessages().remove(m);
                Message.getStoredMessages().remove(m);
                Message.getMessageHashes().remove(hash);
                return "Message: \"" + content + "\" successfully deleted.";
            }
        }
        return "Hash not found.";
    }

    // f. Full report of all STORED messages
    public String displayReport() {
        ArrayList<Message> stored = Message.getStoredMessages();
        if (stored.isEmpty()) return "No stored messages to report.";

        StringBuilder sb = new StringBuilder("===== MESSAGE REPORT =====\n");
        for (Message m : stored) {
            sb.append("Message Hash: ").append(m.getMessageHash()).append("\n");
            sb.append("Recipient: ")   .append(m.getRecipient())  .append("\n");
            sb.append("Message: ")     .append(m.getContent())    .append("\n");
            sb.append("--------------------------\n");
        }
        return sb.toString().trim();
    }
}