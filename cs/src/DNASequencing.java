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
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

/**
 * Methods to sequence DNA strings.
 * @author Rami Dahman
 * @author Elliott Janssen Saldivar
 * @author Mick Ohtake
 */
public class DNASequencing {

    /**
     * Creates a String representing the given DNA sequence.
     * Return null if the aDNASequence parameter is null.
     *
     * @param aDNASequence A DNA sequence.
     * @return the String representation of the DNA sequence
     */
    public static String getSequence(ArrayList<Character> aDNASequence) {
        String ans = "";
        if(!aDNASequence.isEmpty()) {
            for (int i = 0; i < aDNASequence.size(); i++) {
                ans+=aDNASequence.get(i);
            }
        }else {
            return "";
        }
        return ans;
    }

    /**
     * Swaps the first half of the DNA strand with the second half of the DNA strand.
     * Return if aDNASequence is null.
     *
     * @param aDNASequence A DNA sequence.
     */
    public static void swapHalves(ArrayList<Character> aDNASequence) {
        ArrayList<Character> ans = new ArrayList<>();
        double p = aDNASequence.size()/2;
        int n = (int) Math.ceil(p);
        for(int i = 0; i< n; i++) {
            char temp = aDNASequence.get((int)(i + Math.ceil(n)));
            aDNASequence.remove((int)(i + Math.ceil(n)));
            aDNASequence.add((int)(i + Math.ceil(n)), aDNASequence.get(i));
            aDNASequence.remove(i);
            aDNASequence.add(i, temp);
        }

    }


    /**
     * Checks for a specific String sequence within the given DNA sequence.
     * Return false if aDNASequence or sequence are null.
     *
     * @param aDNASequence A DNA sequence.
     * @param sequence A sequence to look for.
     * @return true if the sequence is found, else false
     */
    public static boolean containsSequence(ArrayList<Character> aDNASequence, String sequence) {
        String search = getSequence(aDNASequence);
        if(aDNASequence.isEmpty()){
            return false;
        }
        if(search.contains(sequence)){
            return true;
        }else{
            return false;
        }
    }

    /**
     * This method interacts with the user and manipulates DNA sequences.
     * @param args unused
     */
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter number of nucleotides: ");
        int num = scan.nextInt();
        System.out.println("Enter each nucleotide on a new line");

        ArrayList<Character> dna = new ArrayList<>();

        for(int i = 0; i< num; i++){
            char add = scan.next().toUpperCase().charAt(0);
            if(add == 'A'){
                dna.add(add);
            }else if(add == 'T'){
                dna.add(add);
            }else if(add == 'C'){
                dna.add(add);
            }else if(add == 'G'){
                dna.add(add);
            }
        }
        System.out.println(getSequence(dna));
        swapHalves(dna);
        System.out.println(getSequence(dna));
        System.out.println(containsSequence(dna, "TACG"));
        System.out.println(containsSequence(dna, "GCATTA"));
        System.out.println(containsSequence(dna, "CGCG"));

    }
}
