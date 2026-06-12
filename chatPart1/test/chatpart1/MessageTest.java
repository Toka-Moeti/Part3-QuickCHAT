package chatpart1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;

public class MessageTest {

    @BeforeEach
    public void setUp() {
        // Reset all static collections before each test
        Message.getSentMessages().clear();
        Message.getStoredMessages().clear();
        Message.getDisregardedMessages().clear();
        Message.getMessageHashes().clear();
        Message.getMessageIDs().clear();
        Message.resetTotalMessages();
    }

    @Test
    @DisplayName("Test 1: Sent Messages array correctly populated")
    public void testSentMessagesArrayCorrectlyPopulated() {
        // Test Data: Messages 1 and 4 from specification
        Message msg1 = new Message(1, "+27834557896", "Did you get the cake?", "Sent");
        Message msg4 = new Message(4, "0838884567", "It is dinner time!", "Sent");
        
        msg1.sendMessage();
        msg4.sendMessage();
        
        ArrayList<Message> sentMessages = Message.getSentMessages();
        
        assertEquals(2, sentMessages.size(), "Sent messages array should contain 2 messages");
        assertEquals("Did you get the cake?", sentMessages.get(0).getContent());
        assertEquals("It is dinner time!", sentMessages.get(1).getContent());
    }

    @Test
    @DisplayName("Test 2: Display the longest Message")
    public void testLongestMessage() {
        Message msg1 = new Message(1, "+27834557896", "Did you get the cake?", "Sent");
        Message msg2 = new Message(2, "+27838884567", "Where are you? You are late! I have asked you to be on time.", "Stored");
        Message msg3 = new Message(3, "+27834484567", "Yohoooo, I am at your gate.", "Disregard");
        Message msg4 = new Message(4, "0838884567", "It is dinner time!", "Sent");
        
        msg1.sendMessage();
        msg2.sendMessage();
        msg3.sendMessage();
        msg4.sendMessage();
        
        StoredMessagesMenu smm = new StoredMessagesMenu();
        String longest = smm.longestMessage();
        String expected = "Where are you? You are late! I have asked you to be on time.";
        
        assertEquals(expected, longest, "Longest message should be message 2");
    }

    @Test
    @DisplayName("Test 3: Search for messageID")
    public void testSearchByMessageId() {
        Message msg4 = new Message(4, "0838884567", "It is dinner time!", "Sent");
        msg4.sendMessage();
        
        StoredMessagesMenu smm = new StoredMessagesMenu();
        String result = smm.searchByMessageId(4);
        
        assertTrue(result.contains("It is dinner time!"));
        assertTrue(result.contains("0838884567"));
    }

    @Test
    @DisplayName("Test 4: Search by recipient")
    public void testSearchByRecipient() {
        Message msg2 = new Message(2, "+27838884567", "Where are you? You are late! I have asked you to be on time.", "Stored");
        Message msg5 = new Message(5, "+27838884567", "Ok, I am leaving without you.", "Stored");
        
        msg2.sendMessage();
        msg5.sendMessage();
        
        StoredMessagesMenu smm = new StoredMessagesMenu();
        String result = smm.searchByRecipient("+27838884567");
        
        assertTrue(result.contains("Where are you? You are late! I have asked you to be on time."));
        assertTrue(result.contains("Ok, I am leaving without you."));
    }

    @Test
    @DisplayName("Test 5: Delete a message using a message hash")
    public void testDeleteMessageByHash() {
        Message msg2 = new Message(2, "+27838884567", "Where are you? You are late! I have asked you to be on time.", "Stored");
        msg2.sendMessage();
        
        String hash = msg2.getMessageHash();
        int initialSize = Message.getStoredMessages().size();
        
        StoredMessagesMenu smm = new StoredMessagesMenu();
        String result = smm.deleteMessage(hash);
        
        assertTrue(result.contains("successfully deleted"));
        assertTrue(result.contains("Where are you? You are late! I have asked you to be on time."));
        assertEquals(initialSize - 1, Message.getStoredMessages().size());
    }

    @Test
    @DisplayName("Test 6: Display Report")
    public void testDisplayReport() {
        Message msg1 = new Message(1, "+27834557896", "Did you get the cake?", "Sent");
        Message msg2 = new Message(2, "+27838884567", "Where are you? You are late! I have asked you to be on time.", "Stored");
        Message msg3 = new Message(3, "+27834484567", "Yohoooo, I am at your gate.", "Disregard");
        
        msg1.sendMessage();
        msg2.sendMessage();
        msg3.sendMessage();
        
        StoredMessagesMenu smm = new StoredMessagesMenu();
        String report = smm.displayReport();
        
        assertTrue(report.contains("MESSAGE REPORT"));
        assertTrue(report.contains("Message Hash:"));
        assertTrue(report.contains("Recipient:"));
        assertTrue(report.contains("Message:"));
        assertTrue(report.contains("+27838884567"));
    }
}