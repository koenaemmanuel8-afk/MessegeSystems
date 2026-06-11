/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.messegesystems;

/**
 *
 * @author Administrator
 */

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.util.regex.Pattern;
 import java.util.ArrayList;

public class MessageSystems {



    // USER DETAILS
    private static String storedUsername;
    private static String storedPassword;
    private static String storedPhone;

    // MESSAGE COUNTER
    private static int totalMessagesSent = 0;
    
    // ARRAYS
static ArrayList<String> sentMessages = new ArrayList<>();
static ArrayList<String> storedMessages = new ArrayList<>();
static ArrayList<String> disregardedMessages = new ArrayList<>();
static ArrayList<String> messageHashes = new ArrayList<>();
static ArrayList<String> messageIDs = new ArrayList<>();
static ArrayList<String> recipients = new ArrayList<>();
static ArrayList<String> allMessages = new ArrayList<>();
static ArrayList<String> messages = new ArrayList<>();

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        class Message {
    String id;
    String hash;
    String recipient;
    String text;
    String status; 
}
        
        
        // REGISTRATION
       

        System.out.println("===== REGISTRATION =====");

        // USERNAME
        while (true) {

            System.out.print("Enter username (must contain '_' and max 5 chars): ");
            String username = scanner.nextLine();

            if (checkUsername(username)) {

                storedUsername = username;
                System.out.println("Username successfully captured.");
                break;

            } else {

                System.out.println("Username is not correctly formatted.");
            }
        }

        // PASSWORD
        while (true) {

            System.out.print("Enter password (8+ chars, capital, number, special char): ");
            String password = scanner.nextLine();

            if (checkPassword(password)) {

                storedPassword = password;
                System.out.println("Password successfully captured.");
                break;

            } else {

                System.out.println("Password is not correctly formatted.");
            }
        }

        // PHONE NUMBER
        while (true) {

            System.out.print("Enter SA cellphone (+27XXXXXXXXX): ");
            String phone = scanner.nextLine();

            if (checkPhoneNumber(phone)) {

                storedPhone = phone;
                System.out.println("Phone number successfully added.");
                break;

            } else {

                System.out.println("Cell phone number incorrectly formatted.");
            }
        }

       
        // LOGIN
      

        System.out.println("\n===== LOGIN =====");

        System.out.print("Enter username: ");
        String loginUsername = scanner.nextLine();

        System.out.print("Enter password: ");
        String loginPassword = scanner.nextLine();

        if (loginUser(loginUsername, loginPassword)) {

            System.out.println("Welcome " + loginUsername + ", it is great to see you.");

            // OPEN MENU
            openMenu(scanner);

        } else {

            System.out.println("Username or password incorrect.");
        }

        scanner.close();
    }

    
    // MENU


    public static void openMenu(Scanner scanner) {

        int choice;

        do {

            System.out.println("\n===== QUICKCHAT MENU =====");
            System.out.println("1. Send Messages");
            System.out.println("2. Show recently sent messages");
            System.out.println("3. stored Messeges");
            System.out.println("4. Quit");

            System.out.print("Choose option: ");
            choice = scanner.nextInt();
            
            if (!scanner.hasNextInt()) {
             System.out.println("Invalid input.");
             scanner.nextLine();
           continue;
}
            
            scanner.nextLine();
            

            switch (choice) {

                case 1:
                    sendMessages(scanner);
                    break;

                case 2:
                    displayReport();
                    break;

                case 3:
                    storedMessagesMenu(scanner);
                    break;

                case 4:
                     System.out.println("Goodbye.");
                     break;

                default:
                    System.out.println("Invalid option.");
            }

        } while (choice != 4);
    }

    
    // SEND MESSAGES
  

    public static void sendMessages(Scanner scanner) {

        System.out.print("How many messages do you want to send? ");
        int numberOfMessages = scanner.nextInt();
        scanner.nextLine();

        
        // FOR LOOP
        for (int i = 1; i <= numberOfMessages; i++) {
            
            
         // Message 
         
           System.out.print("Enter your message: ");
           String messageText = scanner.nextLine();
           System.out.println("\nChoose an option:");
           System.out.println("1. Send Message");
           System.out.println("2. Store Message");
           System.out.println("3. Disregard Message");

          int option = scanner.nextInt();
          scanner.nextLine();
            System.out.println("\n===== MESSAGE " + i + " =====");
            
       
            
            // RECIPIENT
            String recipient;

            while (true) {

                System.out.print("Enter recipient cellphone (+27XXXXXXXXX): ");
                recipient = scanner.nextLine();

                if (checkPhoneNumber(recipient)) {
                    break;
                } else {
                    System.out.println("Invalid cellphone number.");
                }
            }

            // MESSAGE NUMBER
            totalMessagesSent++;
            
            
            // MESSAGE ID
            String messageID = createMessageID();

            // MESSAGE HASH
            String messageHash = createMessageHash(totalMessagesSent, messageText);
          switch(option) {

    case 1:
        sentMessages.add(messageText);
        allMessages.add(messageText);
        messageHashes.add(messageHash);
        messageIDs.add(messageID);
        recipients.add(recipient);

        System.out.println("Message successfully sent.");
        break;

    case 2:
        storedMessages.add(messageText);
        allMessages.add(messageText);
        messageHashes.add(messageHash);
        messageIDs.add(messageID);
        recipients.add(recipient);

        System.out.println("Message successfully stored.");
        break;

    case 3:
        disregardedMessages.add(messageText);

        System.out.println("Message disregarded.");
        continue;

    default:
        System.out.println("Invalid option.");
        continue;
}
            
            
            // DISPLAY DETAILS
            displayMessageDetails(
                    totalMessagesSent,
                    messageID,
                    messageHash,
                    recipient,
                    messageText
            );

            // SAVE JSON
            saveMessageToJSON(
                    totalMessagesSent,
                    messageID,
                    messageHash,
                    recipient,
                    messageText
            );
        }
    }

   
    // USERNAME VALIDATION


    public static boolean checkUsername(String username) {

        return username.contains("_") && username.length() <= 5;
    }


    // PASSWORD VALIDATION
 

    public static boolean checkPassword(String password) {

        return password.matches(
                "^(?=.*[A-Z])(?=.*[0-9])(?=.*[@#$%^&+=!]).{8,}$"
        );
    }


    // PHONE VALIDATION


    public static boolean checkPhoneNumber(String phone) {

        return Pattern.matches("^\\+27\\d{9}$", phone);
    }


    // LOGIN


    public static boolean loginUser(String username, String password) {

        return username.equals(storedUsername)
                && password.equals(storedPassword);
    }
      
  
   
    // CREATE MESSAGE ID
   

    public static String createMessageID() {

        long randomID = System.currentTimeMillis();

        String id = String.valueOf(randomID);

       
        return id.substring(id.length() - 10);
    }

    // CREATE MESSAGE HASH
 

    public static String createMessageHash(int messageNumber, String message) {

        String[] words = message.split(" ");
         
        if (message.trim().isEmpty()) {
    return messageNumber + ":EMPTY";
} 
        
        
        String firstWord = words[0].toUpperCase();

        String lastWord = words[words.length - 1].toUpperCase();

        return messageNumber + ":" + firstWord + lastWord;
    }

    
    // DISPLAY MESSAGE DETAILS
   

    public static void displayMessageDetails(
            int messageNumber,
            String messageID,
            String messageHash,
            String recipient,
            String message
    ) {

        System.out.println("\n===== MESSAGE DETAILS =====");

        System.out.println("Message Number : " + messageNumber);
        System.out.println("Message ID     : " + messageID);
        System.out.println("Message Hash   : " + messageHash);
        System.out.println("Recipient      : " + recipient);
        System.out.println("Message        : " + message);
    }

    
    // SAVE TO JSON FILE
  

    public static void saveMessageToJSON(
            int messageNumber,
            String messageID,
            String messageHash,
            String recipient,
            String message
    ) {

        try {

            FileWriter file = new FileWriter("messages.json", true);

            file.write("{\n");
            file.write("\"MessageNumber\":\"" + messageNumber + "\",\n");
            file.write("\"MessageID\":\"" + messageID + "\",\n");
            file.write("\"MessageHash\":\"" + messageHash + "\",\n");
            file.write("\"Recipient\":\"" + recipient + "\",\n");
            file.write("\"Message\":\"" + message + "\"\n");
            file.write("}\n\n");

            file.close();

            System.out.println("Message stored in JSON file.");

        } catch (IOException e) {

            System.out.println("Error saving message.");
        }
    }
    
    // stored messages Menu
    
    public static void storedMessagesMenu(Scanner scanner) {

    int choice;

    do {

        System.out.println("\n===== STORED MESSAGES =====");
        System.out.println("1. Display Sender and Recipient");
        System.out.println("2. Display Longest Message");
        System.out.println("3. Search Message ID");
        System.out.println("4. Search Recipient");
        System.out.println("5. Delete Message Hash");
        System.out.println("6. Display Report");
        System.out.println("7. Back");

        choice = scanner.nextInt();
        scanner.nextLine();

        switch(choice) {

            case 1:
                displaySenderRecipient();
                break;

            case 2:
                displayLongestMessage();
                break;

            case 3:
                System.out.print("Enter Message ID: ");
                searchMessageID(scanner.nextLine());
                break;

            case 4:
                System.out.print("Enter Recipient: ");
                searchRecipient(scanner.nextLine());
                break;

            case 5:
                System.out.print("Enter Hash: ");
                deleteMessageHash(scanner.nextLine());
                break;

            case 6:
                displayReport();
                break;
        }

    } while(choice != 7);
  }

       public static void displaySenderRecipient() {

    for(int i = 0; i < recipients.size(); i++) {

        System.out.println("Sender: " + storedUsername);
        System.out.println("Recipient: " + recipients.get(i));
    }
}
public static void displayLongestMessage() {
    
    if(sentMessages.isEmpty()) {
        System.out.println("No messeges available. ");
        return;
    }
        System.out.println("Longest Message:");
        System.out.println(getLongestMessage());
}

public static String getLongestMessage() {
    
    String longest = sentMessages.get(0);

    for(String msg : sentMessages) {

        if(msg.length() > longest.length()) {
            longest = msg;
        }
    }


        return longest;

}
public static void searchMessageID(String id) {

    for(int i = 0; i < messageIDs.size(); i++) {

        if(messageIDs.get(i).equals(id)) {

            System.out.println("Recipient: " + recipients.get(i));

            if(i < sentMessages.size()) {
                System.out.println("Message: " + sentMessages.get(i));
            } else {
                int storedIndex = i - sentMessages.size();
                if(storedIndex < storedMessages.size()) {
                    System.out.println("Message: " + storedMessages.get(storedIndex));
                }
            }

            return;
        }
    }

    System.out.println("Message ID not found.");
}
public static void searchRecipient(String recipient) {

    boolean found = false;

    for(int i = 0; i < recipients.size(); i++) {

        if(recipients.get(i).equals(recipient)) {

            System.out.println("Message: " + allMessages.get(i));
            found = true;
        }
    }

    if(!found) {
        System.out.println("No messages found.");
    }
}
public static void deleteMessageHash(String hash) {

    for(int i = 0; i < messageHashes.size(); i++) {

        if(messageHashes.get(i).equals(hash)) {
            
            
            String msg = allMessages.get(i);
            
             sentMessages.remove(i);
            storedMessages.remove(i);
            disregardedMessages.remove(i);

            
            allMessages.remove(i);
            recipients.remove(i);
            messageHashes.remove(i);
            messageIDs.remove(i);
                               
                    
            System.out.println("Message deleted.");
            return;
        }
    }

    System.out.println("Hash not found.");
}

public static void displayReport() {

    for(int i = 0; i < allMessages.size(); i++) {

        System.out.println("\n===== MESSAGE REPORT =====");

        System.out.println("Message ID: " + messageIDs.get(i));
        System.out.println("Message Hash: " + messageHashes.get(i));
        System.out.println("Recipient: " + recipients.get(i));
        System.out.println("Message: " + allMessages.get(i));
    }
}


}
