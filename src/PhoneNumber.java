/*
* Course: CSC1110 - 141
 * Fall 2025
 * Week 5 Homework - Phone Numbers
 * Name: Sebastien Huelke
 * Created: 10/3/2025
 */

import java.util.Scanner;

// this program asks for a phone number
// then it splits the phone number into 3 different groups
// and then outputs the phone number as an country, area, and local sub sets of the phone number
// the program does not stop running until prompted with a 'q' to stop running

public class PhoneNumber {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        while (true) {
            // explaining to user text
            System.out.println("Enter a phone number in the form cc-area-local,");
            System.out.println("where cc = country code digits, area = area code digits,");
            System.out.println("and local = local phone digits.");
            System.out.println("Or enter q to quit:");
            // reads what the user input
            String line = in.nextLine();

            // quit option
            if (line.equalsIgnoreCase("q")) {
                break;
            }

            int i = 0;
            // country area
            String country = "";
            for (; i < line.length(); i++) {
                char c  = line.charAt(i);
                if (c == '-') {
                    i++;
                    break;
                } else if (Character.isDigit(c)) {
                    country = country + c;
                }
            }
            // area number
            String area = "";
            for (; i < line.length(); i++) {
                char c  = line.charAt(i);
                if (c == '-') {
                    i++;
                    break;
                } else if (Character.isDigit(c)) {
                    area = area + c;
                }
            }

            // local number
            String local = "";
            for (; i < line.length(); i++) {
                char c = line.charAt(i);
                if (Character.isDigit(c)) {
                    local = local + c;
                }
            }

            // output
            System.out.println("country code = " + country);
            System.out.println("area code = " + area);
            System.out.println("local phone number = " + local);
        }
        in.close();
    }
}
