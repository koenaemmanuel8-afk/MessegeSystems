/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import java.util.regex.Pattern;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


/**
 *
 * @author Administrator
 */
public class UserMessagetest {


    public static boolean checkUsername(String username) {
        return username.contains("_")&& username.length()<= 5; }
    
    public static boolean checkPassword(String password) {
        return password.matches("^(?=.*[A-Z])(?=.*[0-9])(?=.*[@#$%^&+=!]).{8,}$");
    }
    
    public static boolean checkPhoneNumber(String phone) {
        return Pattern.matches("^\\+27\\d{9}$",phone);
        }

    public static String CreateMessageHash(int messageID, String message) {
        
        if (message == null || message.trim().isEmpty()) {
        return messageID + ":EMPTY";
    }

        String[] words = message.split(" ");

        String firstWord = words[0].toUpperCase();
        String lastWord = words[words.length - 1].toUpperCase();

        return messageID + ":" + firstWord + lastWord;
    }
public static boolean testEmptyMessageHash() {
    String expected = "1:EMPTY";
    String actual = CreateMessageHash(1, "");

    return expected.equals(actual);
}
public static boolean checkMessageLength(String message) {

    return message.length() <= 250;
}
 
public static String createMessageID() {
    

  long randomID = System.currentTimeMillis();

        String id = String.valueOf(randomID);

 return id.substring(id.length() - 10);


}

@Test
public void testCheckUsername_Valid() {
    assertTrue(UserMessagetest.checkUsername("k_123"));
}

@Test
public void testCheckUsername_Invalid() {
    assertFalse(UserMessagetest.checkUsername("koena123"));
}

@Test
public void testCheckPassword_Valid() {
    assertTrue(UserMessagetest.checkPassword("Password1!"));
}

@Test
public void testCheckPassword_Invalid() {
    assertFalse(UserMessagetest.checkPassword("password"));
}

@Test
public void testCheckPhoneNumber_Valid() {
    assertTrue(UserMessagetest.checkPhoneNumber("+27831234567"));
}

@Test
public void testCheckPhoneNumber_Invalid() {
    assertFalse(UserMessagetest.checkPhoneNumber("0831234567"));
}

@Test
public void testCreateMessageID_Length() {
    String id = UserMessagetest. createMessageID();
    assertEquals(10, id.length());
}

@Test
public void testCreateMessageHash() {
    String expected = "1:HELLOWORLD";
    String actual =UserMessagetest.CreateMessageHash(1, "Hello World");
    assertEquals(expected, actual);
}

@Test
public void testCreateMessageHash_EmptyMessage() {
    String expected = "1:EMPTY";
    String actual = UserMessagetest.CreateMessageHash(1, "");
    assertEquals(expected, actual);
}

@Test
public void testCheckMessageLength_Valid() {
    assertTrue(UserMessagetest.checkMessageLength("Hello World"));
}

@Test
public void testCheckMessageLength_Invalid() {
    String longMessage = "A".repeat(251);
    assertFalse(UserMessagetest.checkMessageLength(longMessage));
}


}
















