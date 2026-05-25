/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickchatapp;

/**
 *
 * @author Student
 */
public class messageTest { 

  

    public static void main(String[] args) { 

        System.out.println("=================================================="); 

        System.out.println("         RUNNING MESSAGING CLASS UNIT TESTS       "); 

        System.out.println("==================================================\n"); 

  

      

        int currentSentCounter = Message.returnTotalMessagess(); 

  

      

        System.out.println("--- Running Test Unit 1: Message 1 (Send Action) ---"); 

         

        // Mocking the auto-generated components 

        String m1_ID = "2748192034"; // Randomly generated 10-digit number 

        String m1_Recipient = "+27718693002"; // From Test Data Sheet 

        String m1_Text = "Hi Mike, can you join us for dinner tonight?"; // From Test Data Sheet 

         

        // 1. Validate ID constraints 

        boolean m1_idCheck = Message.checkMessageID(m1_ID); 

        System.out.println("Validation - ID length check (<=10): " + (m1_idCheck ? "PASSED" : "FAILED")); 

  

        // 2. Validate Recipient formatting constraints 

        boolean m1_cellCheck =  QuickChatApp.checkRecipientCell(m1_Recipient); 

    

        String cleanM1_Recipient = m1_Recipient.replace("+", ""); 

        boolean m1_recipientValid = Message.checkRecipientCell(cleanM1_Recipient).equals("Valid"); 

        System.out.println("Validation - Recipient format check: " + (m1_recipientValid ? "PASSED" : "FAILED")); 

  

        // 3. Autogenerate Hash validation 

        String m1_Hash = Message.createMessageHash(m1_ID, currentSentCounter, m1_Text); 

        System.out.println("Generated Hash Check: " + m1_Hash); 

  

        // 4. Fire Router Simulation Action 

        System.out.println("\n[Simulating Action: Selecting 'Send']"); 

        String m1_Result = Message.SentMessage("Send Message", m1_ID, m1_Hash, m1_Recipient, m1_Text); 

        System.out.println(m1_Result); 

        System.out.println("--------------------------------------------------\n"); 

  

  

        // ----------------------------------------------------------------- 

        // TEST UNIT 2: MESSAGE 2 - EXPECTED TO DISREGARD 

        // ----------------------------------------------------------------- 

        System.out.println("--- Running Test Unit 2: Message 2 (Discard Action) ---"); 

         

        // Update live tracking counter index state 

        currentSentCounter = Message.returnTotalMessagess(); 

         

        // Mocking requirements 

        String m2_ID = "0819472615";  

        String m2_Recipient = "08575975889"; // From Test Data Sheet 

        String m2_Text = "Hi Keegan, did you receive the payment?"; // From Test Data Sheet 

  

        // 1. Validate constraints 

        boolean m2_idCheck = Message.checkMessageID(m2_ID); 

        System.out.println("Validation - ID length check (<=10): " + (m2_idCheck ? "PASSED" : "FAILED")); 

  

        boolean m2_recipientValid = Message.checkRecipientCell(m2_Recipient).equals("Valid"); 

        System.out.println("Validation - Recipient format check: " + (m2_recipientValid ? "PASSED" : "FAILED")); 

  

        // 2. Autogenerate Hash validation 

        String m2_Hash = Message.createMessageHash(m2_ID, currentSentCounter, m2_Text); 

        System.out.println("Generated Hash Check: " + m2_Hash); 

  

        // 3. Fire Router Simulation Action 

        System.out.println("\n[Simulating Action: Selecting 'Discard']"); 

        String m2_Result = Message.SentMessage("Disregard Message", m2_ID, m2_Hash, m2_Recipient, m2_Text); 

        System.out.println("System Feedback Output: \"" + m2_Result + "\""); 

        System.out.println("--------------------------------------------------\n"); 

  

  

        // ----------------------------------------------------------------- 

        // TEST UNIT 3: LIVE ACCUMULATOR SUMMARY CHECKS 

        // ----------------------------------------------------------------- 

        System.out.println("--- Running Test Unit 3: Accumulator & Session Logs ---"); 

         

        int finalTotalSent = Message.returnTotalMessagess(); // 

        System.out.println("Total Sent Counter Check (Should equal 1): " + finalTotalSent); 

         

        if (finalTotalSent == 1) { 

            System.out.println("Counter Validation Summary: PASSED (Disregarded items were safely excluded)"); 

        } else { 

            System.out.println("Counter Validation Summary: FAILED"); 

        } 

  

        System.out.println("\nPrinting Running Session Logs via printMessages():"); 

        System.out.println(Message.printMessages()); // 

        System.out.println("=================================================="); 

    } 

    private static class Message {

        private static int returnTotalMessagess() {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        private static String createMessageHash(String m1_ID, int currentSentCounter, String m1_Text) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        private static String SentMessage(String send_Message, String m1_ID, String m1_Hash, String m1_Recipient, String m1_Text) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        private static Object checkRecipientCell(String m2_Recipient) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        private static boolean checkMessageID(String m2_ID) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        private static boolean printMessages() {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        public Message() {
        }
    }
    public static String validateMessageLength(String messageText) {  

if (messageText == null || messageText.length() <= 250) { 

 return "Message ready to send."; 

 }  

else { 

 int excess = messageText.length() - 250; 
 return "Message exceeds 250 characters by " + excess + ";  please reduce the size.";  

}  

}  

public static String validateRecipientCellWithFeedback(String recipient) { 

 if (recipient != null && recipient.length() <= 10 && recipient.matches("^[0-9]+$")) { 

 return "Cell phone number successfully captured."; 

 }  

else {  

return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again."; 

 }  

}  

public static String formatIDReport(String messageID) {  

return "Message ID generated: " + messageID;  

} 
} 
