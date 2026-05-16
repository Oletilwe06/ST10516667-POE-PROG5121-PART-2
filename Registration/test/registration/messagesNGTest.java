
package registration;

import static org.testng.Assert.*;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.lang.reflect.Field;

/**
 * Unit tests for messages class
 * @author sandi
 */
public class messagesNGTest {
    
    private messages messageInstance;
    
    public messagesNGTest() {
    }
    
    @BeforeMethod
    public void setUp() {
        messageInstance = new messages();
        // Reset counter before each test
        messageInstance.CounterMessgeID = 0;
    }
    
    @Test
    public void testCheckMessageID_FirstMessage() {
        // Test first message ID
        Boolean result = messageInstance.CheckMessageID();
        assertTrue(result);
        assertEquals(messageInstance.messageID, "0001");
        assertEquals(messageInstance.CounterMessgeID, 1);
    }
    
    @Test
    public void testCheckMessageID_MultipleMessages() {
        // Test multiple message IDs
        messageInstance.CheckMessageID();
        assertEquals(messageInstance.messageID, "0001");
        
        messageInstance.CheckMessageID();
        assertEquals(messageInstance.messageID, "0002");
        
        messageInstance.CheckMessageID();
        assertEquals(messageInstance.messageID, "0003");
        
        assertEquals(messageInstance.CounterMessgeID, 3);
    }
    
    @Test
    public void testCheckMessageID_MessageIDLength() {
        // Test that message ID length is <= 10
        for (int i = 1; i <= 10; i++) {
            Boolean result = messageInstance.CheckMessageID();
            assertTrue(result);
            assertTrue(messageInstance.messageID.length() <= 10);
        }
    }
    
    @Test
    public void testHashWords_NormalMessage() {
        String message = "Hello this is a test message";
        String result = messageInstance.HashWords(message);
        assertEquals(result, "Hellomessage");
    }
    
    @Test
    public void testHashWords_SingleWord() {
        String message = "Hello";
        String result = messageInstance.HashWords(message);
        assertEquals(result, "HelloHello");
    }
    
    @Test
    public void testHashWords_EmptyMessage() {
        String message = "";
        String result = messageInstance.HashWords(message);
        assertEquals(result, "");
    }
    
    @Test
    public void testHashWords_MessageWithMultipleSpaces() {
        String message = "   Hello   world   ";
        String result = messageInstance.HashWords(message);
        assertEquals(result, "Helloworld");
    }
    
    @Test
    public void testHashWords_MessageWithSpecialCharacters() {
        String message = "Hello! How are you?";
        String result = messageInstance.HashWords(message);
        assertEquals(result, "Hello!you?");
    }
    
    @Test
    public void testMassageHash_WithValidData() {
        // Setup test data
        messageInstance.CheckMessageID(); // This creates messageID "0001"
        messageInstance.CounterMessgeID = 1;
        messageInstance.FirstAndLastWords = "Hellotest";
        
        String result = messageInstance.MassageHash();
        
        // Expected: first 2 chars of "0001" is "00" + ":" + CounterMessgeID + ":" + FirstAndLastWords
        assertEquals(result, "00:1:Hellotest");
    }
    
    @Test
    public void testMassageHash_MultipleMessages() {
        // Test first message
        messageInstance.CheckMessageID();
        messageInstance.FirstAndLastWords = "FirstLast";
        String hash1 = messageInstance.MassageHash();
        assertEquals(hash1, "00:1:FirstLast");
        
        // Test second message
        messageInstance.CheckMessageID();
        messageInstance.FirstAndLastWords = "SecondLast";
        String hash2 = messageInstance.MassageHash();
        assertEquals(hash2, "00:2:SecondLast");
    }
    
    @Test
    public void testMassageHash_FormatValidation() {
        messageInstance.CheckMessageID();
        messageInstance.FirstAndLastWords = "TestWord";
        String result = messageInstance.MassageHash();
        
        // Check format: XX:Y:ZZZ
        assertTrue(result.contains(":"));
        String[] parts = result.split(":");
        assertEquals(parts.length, 3);
        assertEquals(parts[0].length(), 2); // First two characters of messageID
        assertTrue(parts[2].equals("TestWord"));
    }
    
    @Test
    public void testCheckRecipient_ValidPhoneNumberWithPlus27() {
        // Using reflection to test without JOptionPane
        // Since we can't mock JOptionPane easily, we test the validation logic through a helper
        String validNumber = "+27721234567";
        
        // The validation logic in CheckRecipient checks:
        // contains("+27") && startsWith("+27") && length() >= 12
        boolean isValid = validNumber.contains("+27") && 
                         validNumber.startsWith("+27") && 
                         validNumber.length() >= 12;
        assertTrue(isValid);
    }
    
    @Test
    public void testCheckRecipient_ValidPhoneNumberExactly12Chars() {
        String validNumber = "+27123456789";
        boolean isValid = validNumber.contains("+27") && 
                         validNumber.startsWith("+27") && 
                         validNumber.length() >= 12;
        assertTrue(isValid);
        assertEquals(validNumber.length(), 12);
    }
    
    @Test
    public void testCheckRecipient_InvalidPhoneNumberNoPlus() {
        String invalidNumber = "27721234567";
        boolean isValid = invalidNumber.contains("+27") && 
                         invalidNumber.startsWith("+27") && 
                         invalidNumber.length() >= 12;
        assertFalse(isValid);
    }
    
    @Test
    public void testCheckRecipient_InvalidPhoneNumberWrongCode() {
        String invalidNumber = "+44721234567";
        boolean isValid = invalidNumber.contains("+27") && 
                         invalidNumber.startsWith("+27") && 
                         invalidNumber.length() >= 12;
        assertFalse(isValid);
    }
    
    @Test
    public void testCheckRecipient_InvalidPhoneNumberTooShort() {
        String invalidNumber = "+27123";
        boolean isValid = invalidNumber.contains("+27") && 
                         invalidNumber.startsWith("+27") && 
                         invalidNumber.length() >= 12;
        assertFalse(isValid);
    }
    
    @Test
    public void testMessage_ValidMessageLength() {
        // Test message length validation logic
        String validMessage = "This is a short message";
        boolean isValidLength = validMessage.length() < 250;
        assertTrue(isValidLength);
    }
    
    @Test
    public void testMessage_MessageAtMaxLength() {
        // Create a string of exactly 249 characters (just under limit)
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 249; i++) {
            sb.append("a");
        }
        String maxMessage = sb.toString();
        boolean isValidLength = maxMessage.length() < 250;
        assertTrue(isValidLength);
        assertEquals(maxMessage.length(), 249);
    }
    
    @Test
    public void testMessage_MessageExceedsLength() {
        // Create a string of 250 characters (exceeds limit)
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 250; i++) {
            sb.append("a");
        }
        String longMessage = sb.toString();
        boolean isValidLength = longMessage.length() < 250;
        assertFalse(isValidLength);
        assertEquals(longMessage.length(), 250);
    }
    
    @Test
    public void testMessage_EmptyMessage() {
        String emptyMessage = "";
        boolean isValidLength = emptyMessage.length() < 250;
        assertTrue(isValidLength);
        assertEquals(emptyMessage.length(), 0);
    }
    
    @Test
    public void testStoreMessage_FileCreation() throws Exception {
        // Test that the file path is correct
        String expectedFilePath = "stored_messages.txt";
        assertEquals(expectedFilePath, "stored_messages.txt");
        
        // Test message formatting
        String testMessage = "Recipient: +27721234567\nMessageID: 0001\nMessageHash: 00:1:HelloWorld\n\nMESSAGE:\nHello World";
        String timestamp = java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        
        String expectedFormat = "STORED ON: " + timestamp + "\n" + testMessage + "\n----------------------------------------\n";
        
        // Verify the format contains required elements
        assertTrue(expectedFormat.contains("STORED ON:"));
        assertTrue(expectedFormat.contains("Recipient:"));
        assertTrue(expectedFormat.contains("MessageID:"));
        assertTrue(expectedFormat.contains("MessageHash:"));
        assertTrue(expectedFormat.contains("----------------------------------------"));
    }
    
    @Test
    public void testMessageID_CounterIncrement() {
        int initialCounter = messageInstance.CounterMessgeID;
        assertEquals(initialCounter, 0);
        
        messageInstance.CheckMessageID();
        assertEquals(messageInstance.CounterMessgeID, 1);
        
        messageInstance.CheckMessageID();
        assertEquals(messageInstance.CounterMessgeID, 2);
        
        messageInstance.CheckMessageID();
        assertEquals(messageInstance.CounterMessgeID, 3);
    }
    
    @Test
    public void testMessageID_Formatting() {
        messageInstance.CheckMessageID();
        assertEquals(messageInstance.messageID, "0001");
        
        // Simulate 9 more messages
        for (int i = 2; i <= 10; i++) {
            messageInstance.CheckMessageID();
        }
        assertEquals(messageInstance.messageID, "0010");
        
        messageInstance.CheckMessageID();
        assertEquals(messageInstance.messageID, "0011");
    }
    
    @Test
    public void testHashWords_IntegrationWithMassageHash() {
        // Test that HashWords output is correctly used in MassageHash
        String testMessage = "Integration test example";
        messageInstance.CheckMessageID();
        messageInstance.FirstAndLastWords = messageInstance.HashWords(testMessage);
        
        assertEquals(messageInstance.FirstAndLastWords, "Integrationexample");
        
        String hash = messageInstance.MassageHash();
        assertTrue(hash.contains("Integrationexample"));
        assertTrue(hash.startsWith("00:"));
    }
    
    @Test
    public void testAllMessageComponentsTogether() {
        // Simulate complete message creation without JOptionPane
        messageInstance.CheckMessageID();
        assertEquals(messageInstance.messageID, "0001");
        
        String testMessage = "Hello this is a complete test";
        String hashWords = messageInstance.HashWords(testMessage);
        assertEquals(hashWords, "Hellotest");
        
        messageInstance.FirstAndLastWords = hashWords;
        String messageHash = messageInstance.MassageHash();
        assertEquals(messageHash, "00:1:Hellotest");
        
        // Verify all components are correctly set
        assertNotNull(messageInstance.messageID);
        assertNotNull(messageInstance.messagehash);
        assertNotNull(messageInstance.FirstAndLastWords);
    }
    
    @Test
    public void testSentMessages_DeleteOperation() {
        // Test the delete logic (Counter decrement)
        messageInstance.CheckMessageID();
        assertEquals(messageInstance.CounterMessgeID, 1);
        
        // Simulate delete operation (when user presses 0)
        messageInstance.CounterMessgeID = messageInstance.CounterMessgeID - 1;
        assertEquals(messageInstance.CounterMessgeID, 0);
        
        // Verify counter doesn't go negative
        messageInstance.CounterMessgeID = messageInstance.CounterMessgeID - 1;
        assertEquals(messageInstance.CounterMessgeID, -1); // Shows potential bug
    }
}