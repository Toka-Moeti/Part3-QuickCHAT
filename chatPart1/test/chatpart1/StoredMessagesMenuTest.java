package chatpart1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

/**
 * Integration tests for StoredMessagesMenu using all test data
 */
public class StoredMessagesMenuTest {

    private StoredMessagesMenu smm;

    @BeforeEach
    public void setUp() {
        // Reset all static collections
        Message.getSentMessages().clear();
        Message.getStoredMessages().clear();
        Message.getDisregardedMessages().clear();
        Message.getMessageHashes().clear();
        Message.getMessageIDs().clear();
        Message.resetTotalMessages();
        
        smm = new StoredMessagesMenu();
        
        // Load all test data from specification
        loadAllTestMessages();
    }

    private void loadAllTestMessages() {
        // Test Data Message 1
        Message msg1 = new Message(1, "+27834557896", "Did you get the cake?", "Sent");
        msg1.sendMessage();
        
        // Test Data Message 2
        Message msg2 = new Message(2, "+27838884567", "Where are you? You are late! I have asked you to be on time.", "Stored");
        msg2.sendMessage();
        
        // Test Data Message 3
        Message msg3 = new Message(3, "+27834484567", "Yohoooo, I am at your gate.", "Disregard");
        msg3.sendMessage();
        
        // Test Data Message 4 (Developer entry with invalid format)
        Message msg4 = new Message(4, "0838884567", "It is dinner time!", "Sent");
        msg4.sendMessage();
        
        // Test Data Message 5
        Message msg5 = new Message(5, "+27838884567", "Ok, I am leaving without you.", "Stored");
        msg5.sendMessage();
    }

    @Test
    public void testCompleteSentMessagesArray() {
        ArrayList<Message> sentMessages = Message.getSentMessages();
        
        // Sent messages should include Message 1 and Message 4
        assertEquals(2, sentMessages.size(), "Should have 2 sent messages");
        
        boolean hasCakeMessage = false;
        boolean hasDinnerMessage = false;
        
        for (Message m : sentMessages) {
            if (m.getContent().equals("Did you get the cake?")) {
                hasCakeMessage = true;
            }
            if (m.getContent().equals("It is dinner time!")) {
                hasDinnerMessage = true;
            }
        }
        
        assertTrue(hasCakeMessage, "Sent messages should contain 'Did you get the cake?'");
        assertTrue(hasDinnerMessage, "Sent messages should contain 'It is dinner time!'");
    }

    @Test
    public void testCompleteLongestMessage() {
        String longest = smm.longestMessage();
        String expected = "Where are you? You are late! I have asked you to be on time.";
        
        assertEquals(expected, longest, "Longest message should be message 2");
    }

    @Test
    public void testCompleteSearchByMessageId() {
        // Search for Message 4 by ID
        String result = smm.searchByMessageId(4);
        assertTrue(result.contains("It is dinner time!"), "Message 4 should be found");
        assertTrue(result.contains("0838884567"), "Recipient should be shown");
    }

    @Test
    public void testCompleteSearchByRecipient() {
        String result = smm.searchByRecipient("+27838884567");
        
        assertTrue(result.contains("Where are you? You are late! I have asked you to be on time."),
                  "Should find first message for recipient");
        assertTrue(result.contains("Ok, I am leaving without you."),
                  "Should find second message for recipient");
    }

    @Test
    public void testCompleteDeleteByHash() {
        // Get message 2's hash and delete it
        Message msg2 = Message.getStoredMessages().get(0); // Message 2 is stored
        String hash = msg2.getMessageHash();
        
        String result = smm.deleteMessage(hash);
        
        assertTrue(result.contains("successfully deleted"), "Should confirm deletion");
        assertTrue(result.contains("Where are you?"), "Should show deleted content");
        
        // Verify message 2 is no longer in stored messages
        for (Message m : Message.getStoredMessages()) {
            assertNotEquals("Where are you? You are late! I have asked you to be on time.", 
                           m.getContent(), "Deleted message should not remain");
        }
    }

    @Test
    public void testCompleteDisplayReport() {
        String report = smm.displayReport();
        
        // Verify report contains all required elements
        assertTrue(report.contains("MESSAGE REPORT"), "Report should have title");
        assertTrue(report.contains("Message Hash:"), "Report should include message hashes");
        assertTrue(report.contains("Recipient:"), "Report should include recipients");
        assertTrue(report.contains("Message:"), "Report should include messages");
        
        // Verify each stored message appears (Messages 2 and 5 are stored)
        assertTrue(report.contains("+27838884567"), "Should show recipient +27838884567");
        assertTrue(report.contains("Where are you?"), "Should show message 2 content");
        assertTrue(report.contains("Ok, I am leaving without you."), "Should show message 5 content");
    }
}