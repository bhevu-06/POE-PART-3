/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package com.mycompany.poe_part_2;

import javax.swing.JPanel;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author RC_Student_Lab
 */
public class POE_PART_2Test {
    
    public POE_PART_2Test() {
    }
    
    @BeforeClass
    public static void setUpClass() {
        System.out.println("=== Starting POE_PART_2 Tests ===");
    }
    
    @AfterClass
    public static void tearDownClass() {
        System.out.println("=== POE_PART_2 Tests Completed ===");
    }
    
    @Before
    public void setUp() {
        System.out.println("--- Setting up test ---");
        // We'll test without directly accessing private fields
    }
    
    @After
    public void tearDown() {
        System.out.println("--- Cleaning up test ---");
    }

    // ==================== LOGIN TESTS ====================

    /**
     * Test of login method with valid credentials
     */
    @Test
    public void testLoginWithValidCredentials() {
        System.out.println("testLoginWithValidCredentials");
        String username = "administrator";
        String password = "5678";
        boolean result = POE_PART_2.login(username, password);
        assertTrue("Login should succeed with valid credentials", result);
    }

    /**
     * Test of login method with invalid username
     */
    @Test
    public void testLoginWithInvalidUsername() {
        System.out.println("testLoginWithInvalidUsername");
        String username = "wronguser";
        String password = "5678";
        boolean result = POE_PART_2.login(username, password);
        assertFalse("Login should fail with invalid username", result);
    }

    /**
     * Test of login method with invalid password
     */
    @Test
    public void testLoginWithInvalidPassword() {
        System.out.println("testLoginWithInvalidPassword");
        String username = "administrator";
        String password = "wrongpass";
        boolean result = POE_PART_2.login(username, password);
        assertFalse("Login should fail with invalid password", result);
    }

    /**
     * Test of login method with empty credentials
     */
    @Test
    public void testLoginWithEmptyCredentials() {
        System.out.println("testLoginWithEmptyCredentials");
        String username = "";
        String password = "";
        boolean result = POE_PART_2.login(username, password);
        assertFalse("Login should fail with empty credentials", result);
    }

    /**
     * Test of login method with null credentials
     */
    @Test
    public void testLoginWithNullCredentials() {
        System.out.println("testLoginWithNullCredentials");
        String username = null;
        String password = null;
        boolean result = POE_PART_2.login(username, password);
        assertFalse("Login should fail with null credentials", result);
    }

    // ==================== MESSAGE VALIDATION TESTS ====================

    /**
     * Test of validateAndSendMessage method with valid data
     */
    @Test
    public void testValidateAndSendMessage_Valid() {
        System.out.println("testValidateAndSendMessage_Valid");
        String recipient = "+27123456789";
        String message = "This is a test message";
        boolean storeOnly = false;
        
        boolean result = POE_PART_2.validateAndSendMessage(recipient, message, storeOnly);
        assertTrue("Valid message should be sent successfully", result);
    }

    /**
     * Test of validateAndSendMessage method with invalid recipient
     */
    @Test
    public void testValidateAndSendMessage_InvalidRecipient() {
        System.out.println("testValidateAndSendMessage_InvalidRecipient");
        String recipient = "invalid";
        String message = "This is a test message";
        boolean storeOnly = false;
        
        boolean result = POE_PART_2.validateAndSendMessage(recipient, message, storeOnly);
        assertFalse("Message with invalid recipient should fail", result);
    }

    /**
     * Test of validateAndSendMessage method with empty message
     */
    @Test
    public void testValidateAndSendMessage_EmptyMessage() {
        System.out.println("testValidateAndSendMessage_EmptyMessage");
        String recipient = "+27123456789";
        String message = "";
        boolean storeOnly = false;
        
        boolean result = POE_PART_2.validateAndSendMessage(recipient, message, storeOnly);
        assertFalse("Empty message should fail", result);
    }

    /**
     * Test of validateAndSendMessage method with null message
     */
    @Test
    public void testValidateAndSendMessage_NullMessage() {
        System.out.println("testValidateAndSendMessage_NullMessage");
        String recipient = "+27123456789";
        String message = null;
        boolean storeOnly = false;
        
        boolean result = POE_PART_2.validateAndSendMessage(recipient, message, storeOnly);
        assertFalse("Null message should fail", result);
    }

    /**
     * Test of validateAndSendMessage method with long message
     */
    @Test
    public void testValidateAndSendMessage_LongMessage() {
        System.out.println("testValidateAndSendMessage_LongMessage");
        String recipient = "+27123456789";
        // Create a message longer than 250 characters
        StringBuilder longMessage = new StringBuilder();
        for (int i = 0; i < 300; i++) {
            longMessage.append("a");
        }
        boolean storeOnly = false;
        
        boolean result = POE_PART_2.validateAndSendMessage(recipient, longMessage.toString(), storeOnly);
        assertFalse("Message longer than 250 characters should fail", result);
    }

    /**
     * Test of validateAndSendMessage method with exact length message
     */
    @Test
    public void testValidateAndSendMessage_ExactLength() {
        System.out.println("testValidateAndSendMessage_ExactLength");
        String recipient = "+27123456789";
        // Create a message of exactly 250 characters
        StringBuilder exactMessage = new StringBuilder();
        for (int i = 0; i < 250; i++) {
            exactMessage.append("a");
        }
        boolean storeOnly = false;
        
        boolean result = POE_PART_2.validateAndSendMessage(recipient, exactMessage.toString(), storeOnly);
        assertTrue("Message of exactly 250 characters should be accepted", result);
    }

    /**
     * Test of validateAndSendMessage method for storage only
     */
    @Test
    public void testValidateAndSendMessage_StoreOnly() {
        System.out.println("testValidateAndSendMessage_StoreOnly");
        String recipient = "+27123456789";
        String message = "This is a stored message";
        boolean storeOnly = true;
        
        boolean result = POE_PART_2.validateAndSendMessage(recipient, message, storeOnly);
        assertTrue("Message should be stored successfully", result);
    }

    // ==================== HASH CREATION TESTS ====================

    /**
     * Test of createHash method with normal message
     */
    @Test
    public void testCreateHash_NormalMessage() {
        System.out.println("testCreateHash_NormalMessage");
        int messageId = 1234;
        int counter = 5;
        String msg = "Hello World Test Message";
        String result = POE_PART_2.createHash(messageId, counter, msg);
        
        assertNotNull("Hash should not be null", result);
        assertTrue("Hash should start with message ID part", result.startsWith("34"));
        assertTrue("Hash should contain counter", result.contains("0005"));
    }

    /**
     * Test of createHash method with empty message
     */
    @Test
    public void testCreateHash_EmptyMessage() {
        System.out.println("testCreateHash_EmptyMessage");
        int messageId = 1234;
        int counter = 5;
        String msg = "";
        String result = POE_PART_2.createHash(messageId, counter, msg);
        
        assertNotNull("Hash should not be null even with empty message", result);
        assertEquals("Hash should have correct format for empty message", "340005", result);
    }

    /**
     * Test of createHash method with single word message
     */
    @Test
    public void testCreateHash_SingleWord() {
        System.out.println("testCreateHash_SingleWord");
        int messageId = 1234;
        int counter = 5;
        String msg = "Hello";
        String result = POE_PART_2.createHash(messageId, counter, msg);
        
        assertNotNull("Hash should not be null", result);
        assertTrue("Hash should contain the word", result.contains("HELLO"));
    }

    /**
     * Test of createHash method with special characters
     */
    @Test
    public void testCreateHash_SpecialCharacters() {
        System.out.println("testCreateHash_SpecialCharacters");
        int messageId = 1234;
        int counter = 5;
        String msg = "Hello! @World#";
        String result = POE_PART_2.createHash(messageId, counter, msg);
        
        assertNotNull("Hash should not be null", result);
        assertTrue("Hash should handle special characters", result.contains("HELLO"));
    }

    // ==================== PANEL CREATION TESTS ====================

    /**
     * Test panel creation methods return non-null panels
     */
    @Test
    public void testPanelCreation_NotNull() {
        System.out.println("testPanelCreation_NotNull");
        
        JPanel loginPanel = POE_PART_2.createLoginPanel();
        assertNotNull("Login panel should be created", loginPanel);
        
        JPanel mainMenuPanel = POE_PART_2.createMainMenuPanel();
        assertNotNull("Main menu panel should be created", mainMenuPanel);
        
        JPanel messagePanel = POE_PART_2.createMessagePanel();
        assertNotNull("Message panel should be created", messagePanel);
        
        JPanel viewMessagesPanel = POE_PART_2.createViewMessagesPanel();
        assertNotNull("View messages panel should be created", viewMessagesPanel);
    }

    /**
     * Test panel creation methods return JPanel instances
     */
    @Test
    public void testPanelCreation_CorrectType() {
        System.out.println("testPanelCreation_CorrectType");
        
        JPanel loginPanel = POE_PART_2.createLoginPanel();
        assertTrue("Login panel should be instance of JPanel", loginPanel instanceof JPanel);
        
        JPanel mainMenuPanel = POE_PART_2.createMainMenuPanel();
        assertTrue("Main menu panel should be instance of JPanel", mainMenuPanel instanceof JPanel);
        
        JPanel messagePanel = POE_PART_2.createMessagePanel();
        assertTrue("Message panel should be instance of JPanel", messagePanel instanceof JPanel);
        
        JPanel viewMessagesPanel = POE_PART_2.createViewMessagesPanel();
        assertTrue("View messages panel should be instance of JPanel", viewMessagesPanel instanceof JPanel);
    }

    // ==================== FUNCTIONALITY TESTS ====================

    /**
     * Test that message operations can be called without exceptions
     */
    @Test
    public void testMessageOperations_NoExceptions() {
        System.out.println("testMessageOperations_NoExceptions");
        
        // These methods should handle any state without throwing exceptions
        try {
            POE_PART_2.showRecentlySentMessages();
            POE_PART_2.displaySenderAndRecipients();
            POE_PART_2.displayLongestMessage();
            POE_PART_2.searchRecipient();
            POE_PART_2.deleteUsingHash();
            POE_PART_2.reportWithFullDetails();
            
            // If we reach here, all methods executed without throwing exceptions
            assertTrue("All message operations should execute without exceptions", true);
        } catch (Exception e) {
            fail("Message operations should not throw exceptions: " + e.getMessage());
        }
    }

    /**
     * Test application lifecycle methods
     */
    @Test
    public void testApplicationLifecycle_NoExceptions() {
        System.out.println("testApplicationLifecycle_NoExceptions");
        
        try {
            POE_PART_2.saveMessagesToJSON();
            POE_PART_2.exitApplication();
            
            // If we reach here, methods executed without throwing exceptions
            assertTrue("Application lifecycle methods should execute without exceptions", true);
        } catch (Exception e) {
            fail("Application lifecycle methods should not throw exceptions: " + e.getMessage());
        }
    }

    /**
     * Test main method can be called
     */
    @Test
    public void testMainMethod_Execution() {
        System.out.println("testMainMethod_Execution");
        String[] args = null;
        
        try {
            POE_PART_2.main(args);
            // If we reach here, main method was callable
            assertTrue("main method should be callable", true);
        } catch (Exception e) {
            fail("main method should not throw exceptions: " + e.getMessage());
        }
    }

    /**
     * Test GUI creation method can be called
     */
    @Test
    public void testCreateAndShowGUI_Execution() {
        System.out.println("testCreateAndShowGUI_Execution");
        
        try {
            POE_PART_2.createAndShowGUI();
            // If we reach here, method was callable
            assertTrue("createAndShowGUI method should be callable", true);
        } catch (Exception e) {
            fail("createAndShowGUI method should not throw exceptions: " + e.getMessage());
        }
    }

    // ==================== EDGE CASE TESTS ====================

    /**
     * Test various edge cases for recipient validation through the public method
     */
    @Test
    public void testRecipientEdgeCases() {
        System.out.println("testRecipientEdgeCases");
        
        // Test various invalid recipient formats
        String[] invalidRecipients = {
            "27123456789",      // Missing +
            "+27",              // Too short
            "+1234567890123",   // Too long
            "+abc12345678",     // Contains letters
            "  +27123456789  ", // With spaces
            "+27 123 456 789"   // With spaces in number
        };
        
        for (String recipient : invalidRecipients) {
            boolean result = POE_PART_2.validateAndSendMessage(recipient, "Test message", false);
            assertFalse("Invalid recipient format should be rejected: " + recipient, result);
        }
    }

    /**
     * Test various valid recipient formats
     */
    @Test
    public void testValidRecipientFormats() {
        System.out.println("testValidRecipientFormats");
        
        String[] validRecipients = {
            "+27123456789",     // Standard format
            "+123456789012",    // 12-digit format
            "+441234567890",    // Different country code
            "+61123456789"      // Another country code
        };
        
        for (String recipient : validRecipients) {
            boolean result = POE_PART_2.validateAndSendMessage(recipient, "Test message", true);
            assertTrue("Valid recipient format should be accepted: " + recipient, result);
        }
    }
}