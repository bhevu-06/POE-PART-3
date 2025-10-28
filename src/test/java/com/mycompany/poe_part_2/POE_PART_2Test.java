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
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
    }
    
    @After
    public void tearDown() {
    }

    /**
     * Test of main method, of class POE_PART_2.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        POE_PART_2.main(args);
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of login method, of class POE_PART_2.
     */
    @Test
    public void testLogin() {
        System.out.println("login");
        String administrator = "";
        String password = "";
        boolean expResult = true;
        boolean result = POE_PART_2.login(administrator, password);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of sendMessage method, of class POE_PART_2.
     */
    //@Test
    //public void testSendMessage() {
      //  System.out.println("sendMessage");
        //POE_PART_2.sendMessage();
        // TODO review the generated test code and remove the default call to fail.
       
   // }

    /**
     * Test of saveMessagesToJSON method, of class POE_PART_2.
     */
    @Test
    public void testSaveMessagesToJSON() {
        System.out.println("saveMessagesToJSON");
        POE_PART_2.saveMessagesToJSON();
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of createAndShowGUI method, of class POE_PART_2.
     */
    @Test
    public void testCreateAndShowGUI() {
        System.out.println("createAndShowGUI");
        POE_PART_2.createAndShowGUI();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of createLoginPanel method, of class POE_PART_2.
     */
    @Test
    public void testCreateLoginPanel() {
        System.out.println("createLoginPanel");
        JPanel expResult = null;
        JPanel result = POE_PART_2.createLoginPanel();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of createMainMenuPanel method, of class POE_PART_2.
     */
    @Test
    public void testCreateMainMenuPanel() {
        System.out.println("createMainMenuPanel");
        JPanel expResult = null;
        JPanel result = POE_PART_2.createMainMenuPanel();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of createMessagePanel method, of class POE_PART_2.
     */
    @Test
    public void testCreateMessagePanel() {
        System.out.println("createMessagePanel");
        JPanel expResult = null;
        JPanel result = POE_PART_2.createMessagePanel();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of createViewMessagesPanel method, of class POE_PART_2.
     */
    @Test
    public void testCreateViewMessagesPanel() {
        System.out.println("createViewMessagesPanel");
        JPanel expResult = null;
        JPanel result = POE_PART_2.createViewMessagesPanel();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of validateAndSendMessage method, of class POE_PART_2.
     */
    @Test
    public void testValidateAndSendMessage() {
        System.out.println("validateAndSendMessage");
        String recipient = "";
        String message = "";
        boolean storeOnly = false;
        boolean expResult = false;
        boolean result = POE_PART_2.validateAndSendMessage(recipient, message, storeOnly);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of createHash method, of class POE_PART_2.
     */
    @Test
    public void testCreateHash() {
        System.out.println("createHash");
        int messageId = 0;
        int counter = 0;
        String msg = "";
        String expResult = "";
        String result = POE_PART_2.createHash(messageId, counter, msg);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of showRecentlySentMessages method, of class POE_PART_2.
     */
    @Test
    public void testShowRecentlySentMessages() {
        System.out.println("showRecentlySentMessages");
        POE_PART_2.showRecentlySentMessages();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of displaySenderAndRecipients method, of class POE_PART_2.
     */
    @Test
    public void testDisplaySenderAndRecipients() {
        System.out.println("displaySenderAndRecipients");
        POE_PART_2.displaySenderAndRecipients();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of displayLongestMessage method, of class POE_PART_2.
     */
    @Test
    public void testDisplayLongestMessage() {
        System.out.println("displayLongestMessage");
        POE_PART_2.displayLongestMessage();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of searchRecipient method, of class POE_PART_2.
     */
    @Test
    public void testSearchRecipient() {
        System.out.println("searchRecipient");
        POE_PART_2.searchRecipient();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of deleteUsingHash method, of class POE_PART_2.
     */
    @Test
    public void testDeleteUsingHash() {
        System.out.println("deleteUsingHash");
        POE_PART_2.deleteUsingHash();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of reportWithFullDetails method, of class POE_PART_2.
     */
    @Test
    public void testReportWithFullDetails() {
        System.out.println("reportWithFullDetails");
        POE_PART_2.reportWithFullDetails();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of exitApplication method, of class POE_PART_2.
     */
    @Test
    public void testExitApplication() {
        System.out.println("exitApplication");
        POE_PART_2.exitApplication();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
