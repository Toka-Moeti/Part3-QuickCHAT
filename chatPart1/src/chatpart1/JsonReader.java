package chatpart1;

import java.io.FileReader;
import java.util.ArrayList;
import java.util.Scanner;

public class JsonReader {

    public static void loadStoredMessages(String filePath) {
        try {
            FileReader fr = new FileReader(filePath);
            Scanner sc = new Scanner(fr);
            StringBuilder sb = new StringBuilder();

            while (sc.hasNextLine()) {
                sb.append(sc.nextLine());
            }
            sc.close();

            String json = sb.toString().trim();

            // Remove the outer square brackets [ ]
            json = json.substring(1, json.length() - 1);

            // Split each message block by },{
            String[] blocks = json.split("\\},\\s*\\{");

            for (String block : blocks) {
                // Clean up the block
                block = block.replace("{", "").replace("}", "");

                // Pull out each value
                String recipient = extractValue(block, "recipient");
                String message   = extractValue(block, "message");
                String flag      = extractValue(block, "flag");
                int messageId    = Integer.parseInt(extractValue(block, "messageId"));

                // Create message and add to correct array
                new Message(messageId, recipient, message, flag).sendMessage();
            }

            System.out.println("Stored messages loaded successfully.");

        } catch (Exception e) {
            System.out.println("Could not load stored messages: " + e.getMessage());
        }
    }

    public static void saveStoredMessages(String filePath) {
        try {
            ArrayList<Message> stored = Message.getStoredMessages();
            StringBuilder sb = new StringBuilder("[\n");

            for (int i = 0; i < stored.size(); i++) {
                Message m = stored.get(i);
                sb.append("  {\n");
                sb.append("    \"messageId\": ").append(m.getMessageId()).append(",\n");
                sb.append("    \"recipient\": \"").append(m.getRecipient()).append("\",\n");
                sb.append("    \"message\": \"").append(m.getContent()).append("\",\n");
                sb.append("    \"flag\": \"").append(m.getFlag()).append("\"\n");
                sb.append("  }");
                if (i < stored.size() - 1) sb.append(",");
                sb.append("\n");
            }

            sb.append("]");

            java.io.FileWriter fw = new java.io.FileWriter(filePath);
            fw.write(sb.toString());
            fw.close();

            System.out.println("Messages saved to file.");

        } catch (Exception e) {
            System.out.println("Could not save messages: " + e.getMessage());
        }
    }

    // Helper method to pull a value out of the JSON text
    private static String extractValue(String block, String key) {
        String search = "\"" + key + "\"";
        int keyIndex = block.indexOf(search);
        if (keyIndex == -1) return "";

        int colonIndex = block.indexOf(":", keyIndex);
        int start = block.indexOf("\"", colonIndex + 1);

        // Handle numbers (no quotes)
        if (start == -1 || block.charAt(colonIndex + 1) != ' ' &&
            !String.valueOf(block.charAt(colonIndex + 2)).equals("\"")) {
            String numStr = block.substring(colonIndex + 1).trim();
            return numStr.split("[,}]")[0].trim();
        }

        int end = block.indexOf("\"", start + 1);
        return block.substring(start + 1, end);
    }
}