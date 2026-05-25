package com.mycompany.quickchatapp;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Student
 */
public class QuickChatAppMessageUnitTests {
    private static void assertEquals(String expected, String actual, String testName) { 
   if (expected != null && expected.equals(actual)) { 
       System.out.println("[PASS] " + testName); 
   } else { 
       System.out.println("[FAIL] " + testName); 
       System.out.println("   Expected: " + expected); 
       System.out.println("   Actual:   " + actual); 
   } 
} 
 
private static void assertTrue(boolean condition, String testName) { 
   if (condition) { 
       System.out.println("[PASS] " + testName); 
   } else { 
       System.out.println("[FAIL] " + testName + " (Expected true, got false)"); 
   } 
} 
 
private static void assertNotNull(Object obj, String testName) { 
   if (obj != null) { 
       System.out.println("[PASS] " + testName); 
   } else { 
       System.out.println("[FAIL] " + testName + " (Expected non-null value, got null)"); 
   } 
} 
 
// --- Automated Main Runner Execution Path --- 
public static void main(String[] args) { 
   System.out.println("\n========================================="); 
   System.out.println("      RUNNING CHATAPP MESSAGE TESTS       "); 
   System.out.println("========================================="); 
 
   // ------------------------------------------------------------- 
   // Scenario 1: Sending a valid message 
   // ------------------------------------------------------------- 
   System.out.println("\n--- Scenario 1: Valid Message Lifecycle ---"); 
    
   // Clear global tracking counters before starting this scenario 
   Message.resetTotalMessages(); 
 
   String mockMessageId = "1234567890"; 
   String recipientNumber = "+27718693002"; 
   String messageText = "Hi Mike, can you join us for dinner tonight?"; 
 
   // Instantiate the object under test 
   Message messageOne = new Message(mockMessageId, recipientNumber, messageText); 
 
   // Core attribute validations 
   assertTrue(messageOne.checkMessageID(), "Message ID validation matches format constraints"); 
   assertEquals("Valid Recipient", messageOne.checkRecipientCell(), "Recipient country codes pass format matching regex templates"); 
 
   // Metadata tracking hash validation 
   String generatedHash; 
        generatedHash = messageOne.createMessageHash();
   assertNotNull(generatedHash, "Unique message state identifier string generated successfully"); 
   assertEquals(generatedHash.toUpperCase(), generatedHash, "Message tracking digest string defaults strictly to uppercase rules"); 
 
   // Programmatically simulate choice 1 (Send Message) 
   String actionResultOne = messageOne.executeMessageAction(1, -1); 
   assertEquals("Message successfully sent", actionResultOne, "Console transmission response maps option 1 to transmission confirmations"); 
   assertTrue(messageOne.returnTotalMessages() >= 1, "Global message transmission ledger increment tracking works correctly"); 
 
   System.out.println("\n--- Scenario 2: Error Bounds & Deletion Lifecycles ---"); 
 
   String mockMessageIdTwo = "9876543210"; 
   String invalidRecipientNumber = "08575975889"; // Invalid: Missing required +27 country prefix 
   String messageTextTwo = "Hi Keegan, did you receive the payment?"; 
 
   // Instantiate the second object under test 
   Message messageTwo = new Message(mockMessageIdTwo, invalidRecipientNumber, messageTextTwo); 
 
   // Input data constraint failure validation 
   assertEquals("Invalid Recipient", messageTwo.checkRecipientCell(), "Verification catches baseline number inputs lacking international prefixes"); 
 
   // Programmatically simulate choice 2 (Disregard Message) followed by confirmation code 0 (Confirm Delete) 
   String actionResultTwo = messageTwo.executeMessageAction(2, 0); 
   assertEquals("Message deleted successfully", actionResultTwo, "Deletion command workflows safely strip contextual data records out of system allocations"); 
 
   System.out.println("\n========================================="); 
   System.out.println("          ALL TEST SCENARIOS COMPLETE    "); 
   System.out.println("========================================="); 
} 

}
