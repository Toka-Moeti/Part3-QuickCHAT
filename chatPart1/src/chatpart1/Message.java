package chatpart1;

import java.util.ArrayList;

public class Message {

    private static int totalMessages = 0;

    // The 5 lists the assignment asks for
    private static ArrayList<Message> sentMessages        = new ArrayList<>();
    private static ArrayList<Message> disregardedMessages = new ArrayList<>();
    private static ArrayList<Message> storedMessages      = new ArrayList<>();
    private static ArrayList<String>  messageHashes       = new ArrayList<>();
    private static ArrayList<Integer> messageIDs          = new ArrayList<>();

    // Each message has these 5 pieces of info
    private int    messageId;
    private String recipient;
    private String content;
    private String messageHash;
    private String flag;

    public Message(int messageId, String recipient, String content, String flag) {
        this.messageId   = messageId;
        this.recipient   = recipient;
        this.content     = content;
        this.flag        = flag;
        this.messageHash = generateHash(messageId, content);
    }

    // Builds the hash from ID + first word + last word
    private String generateHash(int id, String content) {
        String[] words   = content.trim().split("\\s+");
        String firstWord = words[0].toUpperCase();
        String lastWord  = words[words.length - 1].toUpperCase();
        String idPart    = String.format("%02d", id);
        return idPart + ":" + firstWord + ":" + lastWord;
    }

    public String sendMessage() {
        if (!checkRecipientCell()) return "Cell number incorrectly formatted.";
        if (content.length() > 250) return "Message exceeds 250 characters.";

        // Put message in the right list based on its flag
        switch (flag.toLowerCase()) {
            case "sent":      sentMessages.add(this);        totalMessages++; break;
            case "stored":    storedMessages.add(this);      break;
            case "disregard": disregardedMessages.add(this); break;
        }

        messageHashes.add(this.messageHash);
        messageIDs.add(this.messageId);
        return "Message successfully added.";
    }

    public boolean checkRecipientCell() {
        return recipient.matches("^\\+27\\d{9}$");
    }

    // Resets total messages counter — needed for unit tests
    public static void resetTotalMessages() {
        totalMessages = 0;
    }

    // All the getters
    public static int returnTotalMessages()                   { return totalMessages; }
    public static ArrayList<Message> getSentMessages()        { return sentMessages; }
    public static ArrayList<Message> getStoredMessages()      { return storedMessages; }
    public static ArrayList<Message> getDisregardedMessages() { return disregardedMessages; }
    public static ArrayList<String>  getMessageHashes()       { return messageHashes; }
    public static ArrayList<Integer> getMessageIDs()          { return messageIDs; }

    public int    getMessageId()   { return messageId; }
    public String getRecipient()   { return recipient; }
    public String getContent()     { return content; }
    public String getMessageHash() { return messageHash; }
    public String getFlag()        { return flag; }
}