/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quickchatapp;

/**
 *
 * @author Student
 */
import java.util.Scanner; 
import java.util.Random;  

public class QuickChatApp {  

    static String storedUsername = ""; 
    static String storedPassword = "";  
    static String storedCellNumber = "";  

    // Synchronized Username method
    static boolean checkUserName(String username){  
        if (username.length() > 5){ 
            System.out.println("Username must not exceed 5 characters."); 
            return false;  
        } 
        if (!username.contains("_")){  
            System.out.println("Username must contain an underscore(_)."); 
            return false;   
        } 
        if (!username.matches(".*[A-Z].*")){  
            System.out.println("Username must contain at least one capital letter."); 
            return false;   
        } 
        return true; 
    }  

    
    static boolean checkPasswordComplexity(String password){ 
        if(password.length() < 8){  
            System.out.println("Password must be at least 8 characters long."); 
            return false;   
        } 
        if(!password.matches(".*[A-Z].*")){  
            System.out.println("Password must contain a capital letter."); 
            return false; 
        }  
        if(!password.matches(".*\\d.*")){  
            System.out.println("Password must have at least one number."); 
            return false; 
        }  
        if(!password.matches(".*[@$!%*?&].*")){  
            System.out.println("Password must have a special character.");  
            return false;   
        }  
        return true; 
    }  

    // checkCellphoneNumber method 
    static boolean checkCellPhoneNumber(String cellNumber){ 
        if(cellNumber.matches("^(?:\\+27|0)[6-8][0-9]{8}$")){ 
            return true;  
        }  
        System.out.println("Cell number must be a valid SA number (e.g., +27XXXXXXXXX or 0XXXXXXXXX)"); 
        return false; 
    }  

    // Registering the user 
    static String registerUser(String username, String password, String cellNumber){ 
        if (!checkUserName(username)){ 
            return "Registration failed: username is incorrect."; 
        }   
        if(!checkPasswordComplexity(password)){ 
            return "Registration failed: incorrectly formatted password.";  
        }   
        if(!checkCellPhoneNumber(cellNumber)){ 
            return "Registration failed: cell number is incorrectly formatted."; 
        }  

        storedPassword = password; 
        storedUsername = username; 
        storedCellNumber = cellNumber;  

        return "Registration successful! Welcome to ChatApp, " + username + ".";  
    }  

    public static void main(String[] args) {  
        Scanner input = new Scanner(System.in);  
        Random rand = new Random();  

        int maxMessages = 0; 
        int messagesSent = 0;  

        System.out.println("How many messages would you like to send? "); 
        maxMessages = input.nextInt(); 
        input.nextLine(); // Clear scanner buffer  

        String username; 
        String cellNumber; 
        String password;  

        // Registration Loop
        System.out.println("-----Register----");  
        while(true){ 
            System.out.println("Enter username: "); 
            username = input.nextLine(); 

            if (checkUserName(username)) {
                System.out.println("Username successfully captured."); 
                break; 
            }
        } 

        // Password Loop
        while(true){  
            System.out.println("Enter password: "); 
            password = input.nextLine();  

            if (checkPasswordComplexity(password)) {
                System.out.println("Password is correctly formatted.");  
                break;  
            }  
        }  

        // Cell Number Loop
        while (true) { 
            System.out.print("Enter cell number: "); 
            cellNumber = input.nextLine(); 

            if (checkCellPhoneNumber(cellNumber)) { 
                System.out.println("Cell number correctly formatted!"); 
                break;  
            } 
        } 

        // Call the registration function to save state
        String registrationResult = registerUser(username, password, cellNumber);  
        System.out.println(registrationResult + "\n");

        // Login System 
        System.out.println("-----Login-----");  
        System.out.println("Enter username: "); 
        String loginUser = input.nextLine();  

        System.out.println("Enter password: "); 
        String loginPass = input.nextLine();  

        if (loginUser.equals(storedUsername) && loginPass.equals(storedPassword)) { 
            System.out.println("Login successful!"); 
            System.out.println("Welcome to QuickChat " + storedUsername);  

            // Main App Menu Loop
            while(true){ 
                System.out.println("\n---Menu Options--"); 
                System.out.println("1) Send Messages.");  
                System.out.println("2) Show recently sent messages."); 
                System.out.println("3) Quit."); 
                System.out.print("Choose an option: ");  

                String menuChoice = input.nextLine();  
                
                if (menuChoice.equals("1")) {  
                    if (messagesSent >= maxMessages) {  
                        System.out.println("Error: You can only enter the set number of messages (" + maxMessages + ").");  
                    } else {  
                        String recipient = "";  
                        while(true) {  
                            System.out.print("Enter recipient cell number: ");  
                            recipient = input.nextLine();  
                            if(checkRecipientCell(recipient)) {  
                                break;  
                            } else {  
                                System.out.println("Invalid recipient! Must be numbers only and not exceed 10 characters.");  
                            }  
                        }  
                        
                        // Message Entry & Length Check  
                        String userMessage = "";  
                        while(true) {  
                            System.out.print("Enter your message text: ");  
                            userMessage = input.nextLine();  
                            if (userMessage.length() <= 250) {  
                                System.out.println("Message description meets the requirements.");  
                                break;  
                            } else {  
                                System.out.println("Please enter a message of less than 250 characters.");  
                            }  
                        }  
                        
                        // 10-Digit ID Generation  
                        String messageID = "";  
                        for(int i = 0; i < 10; i++){  
                            int randomNumber = rand.nextInt(10);  
                            messageID = messageID + randomNumber;  
                        }  
                        
                        // Message Hash Generator  
                        String firstTwo = "" + messageID.charAt(0) + messageID.charAt(1);  
                        
                        int firstSpace = userMessage.indexOf(" ");  
                        String firstWord = "";  
                        if (firstSpace == -1) {  
                            firstWord = userMessage;   
                        } else {  
                            firstWord = userMessage.substring(0, firstSpace);  
                        }  
                        
                        int lastSpace = userMessage.lastIndexOf(" ");  
                        String lastWord = "";  
                        if (lastSpace == -1) {  
                            lastWord = userMessage;   
                        } else {  
                            lastWord = userMessage.substring(lastSpace + 1);  
                        }  
                        
                        String messageHash = (firstTwo + ":" + messagesSent + ":" + firstWord + lastWord).toUpperCase();  
                            
                        System.out.println("\nSelect an option:");  
                        System.out.println("- Send Message");  
                        System.out.println("- Disregard Message");  
                        System.out.println("- Store message to send later");  
                        System.out.print("Enter choice: ");  
                        String subMenuChoice = input.nextLine();  
                        
                        if(subMenuChoice.equalsIgnoreCase("Send Message")){  
                            messagesSent++;  
                            System.out.println("Message successfully sent.");  
                            System.out.println("Message ID: " + messageID);  
                            System.out.println("Message Hash: " + messageHash);  
                            System.out.println("Recipient: " + recipient);  
                            System.out.println("Message: " + userMessage);  
                        }  
                        else if(subMenuChoice.equals("0") || subMenuChoice.equalsIgnoreCase("Disregard Message")){  
                            System.out.println("Message disregarded.");  
                        }  
                        else if(subMenuChoice.equalsIgnoreCase("Store message to send later")){  
                            System.out.println("Message successfully stored.");  
                        }  
                    }   
                }   
                else if(menuChoice.equals("2")){  
                    System.out.println("Coming Soon.");  
                }  
                else if(menuChoice.equals("3")){  
                    System.out.println("Quitting Application...");  
                    break;  
                }  
                else{  
                    System.out.println("Invalid Option. Try Again.");  
                }  
            } 
        } else { 
            System.out.println("Login Failed!"); 
        }  

        System.out.println("Total number of messages sent: " + messagesSent);  
        input.close();  
    }  

    public static boolean checkRecipientCell(String recipient){
        if((recipient == null || recipient.length() > 10) || !recipient.matches("^[0-9]+$")){
        } else {
            return true;
        }
        return false;
    }
} 

 