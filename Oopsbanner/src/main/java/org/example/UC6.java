package org.example;
/**
 * OOPSBannerApp
 *
 * This program prints "OOPS" as a banner by
 * generating each character using helper methods.
 *
 * @author
 * @version 1.0
 */
public class UC6 {

    // Method to generate 'O'
    public static String[] getO() {
        return new String[] {
                " ***** ",
                "*     *",
                "*     *",
                "*     *",
                "*     *",
                "*     *",
                " ***** "
        };
    }

    // Method to generate 'P'
    public static String[] getP() {
        return new String[] {
                " ***** ",
                "*     *",
                "*     *",
                " ***** ",
                "*      ",
                "*      ",
                "*      "
        };
    }

    // Method to generate 'S'
    public static String[] getS() {
        return new String[] {
                " ***** ",
                "*      ",
                "*      ",
                " ***** ",
                "      *",
                "      *",
                " ***** "
        };
    }

    public static void main(String[] args) {

        String[] o1 = getO();
        String[] o2 = getO();
        String[] p  = getP();
        String[] s  = getS();

        // Combine characters line by line
        String[] banner = new String[7];

        for (int i = 0; i < 7; i++) {
            banner[i] = o1[i] + "  " + o2[i] + "  " + p[i] + "  " + s[i];
        }

        // Print banner
        for (String line : banner) {
            System.out.println(line);
        }
    }
}
