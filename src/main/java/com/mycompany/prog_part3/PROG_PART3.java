/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.prog_part3;

/**
 *
 * @author Student
 */
import java.io.*;
import java.nio.file.*;
import java.util.*;
import javax.swing.JOptionPane;

public class PROG_PART3 {
    private static String storedUsername = "";
    private static String storedPassword = "";
    private static String storedCell = "";
    private static List<String> sentMessages = new ArrayList<>();
    private static final String JSON_FILE = "stored_messages.json";

    public static void main(String[] args) {
        loadMessagesFromJson();
        int choice;

        do {
            String menu = "=== QuickChat App ===\n" +
                          "1. Register\n" +
                          "2. Login\n" +
                          "3. Send Message\n" +
                          "4. Show Reports\n" +
                          "5. Quit\n" +
                          "Enter choice:";
            choice = Integer.parseInt(JOptionPane.showInputDialog(menu));

            switch(choice) {
                case 1: registerUser(); break;
                case 2: loginUser(); break;
                case 3: sendMessage(); break;
                case 4: showReports(); break;
                case 5: saveMessagesToJson();
                        JOptionPane.showMessageDialog(null, "Goodbye!");
                        break;
                default: JOptionPane.showMessageDialog(null, "Invalid choice");
            }
        } while(choice!= 5);
    }

    public static boolean checkUserName(String username) {
        return username.contains("_") && username.length() <= 5;
    }

    public static boolean checkPasswordComplexity(String password) {
        return password.length() >= 8 &&
               password.matches(".*[A-Z].*") &&
               password.matches(".*[0-9].*") &&
               password.matches(".*[!@#$%^&*].*");
    }

    public static boolean checkCellPhoneNumber(String cell) {
        return cell.matches("\\+27[0-9]{9}");
    }

    public static String registerUser(String username, String password, String cell) {
        if(!checkUserName(username)) return "Username incorrectly formatted";
        if(!checkPasswordComplexity(password)) return "Password does not meet complexity";
        if(!checkCellPhoneNumber(cell)) return "Cell number incorrectly formatted";

        storedUsername = username;
        storedPassword = password;
        storedCell = cell;
        return "User registered successfully";
    }

    public static boolean loginUser(String username, String password) {
        return username.equals(storedUsername) && password.equals(storedPassword);
    }

    public static String returnLoginStatus(String username, String password, String firstName, String lastName) {
        if(loginUser(username, password)) {
            return "Welcome " + firstName + lastName + ", it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again";
        }
    }

    private static void registerUser() {
        String user = JOptionPane.showInputDialog("Enter username:");
        String pass = JOptionPane.showInputDialog("Enter password:");
        String cell = JOptionPane.showInputDialog("Enter cell +27...");
        JOptionPane.showMessageDialog(null, registerUser(user, pass, cell));
    }

    private static void loginUser() {
        String user = JOptionPane.showInputDialog("Username:");
        String pass = JOptionPane.showInputDialog("Password:");
        JOptionPane.showMessageDialog(null, returnLoginStatus(user, pass, "User", ""));
    }

    private static void sendMessage() {
        String msg = JOptionPane.showInputDialog("Enter message to send:");
        if(msg!= null &&!msg.isEmpty()) {
            sentMessages.add(msg);
            JOptionPane.showMessageDialog(null, "Message sent and saved");
        }
    }

    private static void showReports() {
        String[] options = {"1. Sent Messages", "2. Delete Message", "3. Display Longest Message", "4. Search Message", "5. Search by Recipient", "6. Print Sent Messages to JSON", "7. Back"};
        String choice = (String) JOptionPane.showInputDialog(null, "Reports Menu", "Menu", JOptionPane.QUESTION_MESSAGE, null, options, options[0]);

        if(choice!= null) {
            if(choice.startsWith("6")) {
                saveMessagesToJson();
                JOptionPane.showMessageDialog(null, "Messages saved to " + JSON_FILE);
            }
        }
    }

    private static void saveMessagesToJson() {
        try {
            StringBuilder json = new StringBuilder("[\n");
            for(int i = 0; i < sentMessages.size(); i++) {
                json.append(" {\"message\": \"").append(sentMessages.get(i)).append("\"}");
                if(i < sentMessages.size() - 1) json.append(",");
                json.append("\n");
            }
            json.append("]");

            Files.write(Paths.get(JSON_FILE), json.toString().getBytes());
        } catch(IOException e) {
            JOptionPane.showMessageDialog(null, "Error saving file: " + e.getMessage());
        }
    }

    private static void loadMessagesFromJson() {
        try {
            if(Files.exists(Paths.get(JSON_FILE))) {
                String content = new String(Files.readAllBytes(Paths.get(JSON_FILE)));
            }
        } catch(IOException e) {
        }
    }
}