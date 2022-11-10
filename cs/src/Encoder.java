///////////////////////// TOP OF FILE COMMENT BLOCK ////////////////////////////
//
// Title:           descriptive title of the program making use of this file
// Course:          course number, term, and year
//
// Author:          your name
// Email:           your @wisc.edu email address
// Lecturer's Name: name of your lecturer
//
///////////////////////////////// CITATIONS ////////////////////////////////////
//
// Source or Recipient; Description
// Examples (REMOVE in your code - unless Jane Doe helped you and you helped John Doe accordingly):
// Jane Doe; helped me with for loop in reverse method
// https://docs.oracle.com/javase/tutorial/java/nutsandbolts/for.html;
//         counting for loop
// John Doe; I helped with switch statement in main method.
//
/////////////////////////////// 80 COLUMNS WIDE ////////////////////////////////

import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * This class has methods to encode and decode messages.
 *
 * @author Ruby Wang
 * @author ADD YOUR NAME WHEN YOU CONTRIBUTE
 */
public class Encoder {

    /**
     * This method takes in a message in String and shift
     * each letter in the String to the right according to the ASCII table
     * by ENCODE_SHIFTING positions.
     * e.g. abcxyz -> fghcde.
     * Add the shifted string to the end of encodedMessages ArrayList.
     *
     * @param encodedMessages The list of encoded messages
     * @param message the input String waiting to be encoded
     */
    public static void encodeMessage(ArrayList<String> encodedMessages, String message) {
        final int ENCODE_SHIFTING = 5;
        final int CHAR_START_INDEX = 'a';
        final int CHARACTER_COUNT = 26;
        char[] list = message.toCharArray();
        String ans = "";
        for(int i =0; i<list.length; i++){
            int a = list[i] + ENCODE_SHIFTING;
            char add = (char)a;
            ans += String.valueOf(add);
        }
        encodedMessages.add(ans);

    }

    /**
     * This method deletes the stored message in the index position of
     * encodedMessages ArrayList. If the index value is valid, then delete
     * the message and return True; else, return false;
     *
     * @param encodedMessages The list of encoded messages
     * @param index the index of where the message should be removed in
     *              encodedMessage ArrayList
     * @return true if successfully deleted, otherwise return false
     */
    public static boolean deleteMessage(ArrayList<String> encodedMessages, int index) {

        try{
            encodedMessages.remove(index);
        }catch(IndexOutOfBoundsException e){
            return false;
        }
        return true;

    }

    /**
     * Aggregate all messages stored in encodedMessage ArrayList into
     * one String. Separate different messages using the next line character('\n').
     * @param encodedMessages The list of encoded messages
     * @return the aggregated message
     */
    public static String getEncodedMessage(ArrayList<String> encodedMessages) {
        String ans = "";
        for(int i = 0; i< encodedMessages.size(); i++){
            ans += encodedMessages + System.lineSeparator();
        }
        return ans;
    }

    /**
     * The main method takes in messages and indexes from users which
     * includes a unit test for each method.
     * You don't need to edit anything here!
     *
     * @param args unused
     */
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        ArrayList<String> encodedMessages = new ArrayList<>();

        System.out.println("Please enter 3 words to encrypt followed by 2 integer delete position"
                + " signals.");
        String firstMessage = scnr.next();
        String secondMessage = scnr.next();
        String thirdMessage = scnr.next();
        int firstIndex = scnr.nextInt();
        int secondIndex = scnr.nextInt();

        encodeMessage(encodedMessages, firstMessage);
        encodeMessage(encodedMessages, secondMessage);
        encodeMessage(encodedMessages, thirdMessage);
        System.out.println("current encoded message: " + getEncodedMessage(encodedMessages));

        System.out.println(deleteMessage(encodedMessages, firstIndex));
        System.out.println("current encoded message: " + getEncodedMessage(encodedMessages));

        System.out.println(deleteMessage(encodedMessages, secondIndex));
        System.out.println("current encoded message: " + getEncodedMessage(encodedMessages));
    }
}
