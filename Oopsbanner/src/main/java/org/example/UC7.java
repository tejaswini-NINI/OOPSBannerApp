package org.example;

/**
 * OOPSBannerApp
 *
 * This program prints "OOPS" as a banner using
 * CharacterPattern class for better modularity.
 *
 * @author
 * @version 1.0
 */
public class UC7 {

    public static void main(String[] args) {

        // Define patterns
        CharacterPattern O = new CharacterPattern('O', new String[] {
                " ***** ",
                "*     *",
                "*     *",
                "*     *",
                "*     *",
                "*     *",
                " ***** "
        });

        CharacterPattern P = new CharacterPattern('P', new String[] {
                " ***** ",
                "*     *",
                "*     *",
                " ***** ",
                "*      ",
                "*      ",
                "*      "
        });

        CharacterPattern S = new CharacterPattern('S', new String[] {
                " ***** ",
                "*      ",
                "*      ",
                " ***** ",
                "      *",
                "      *",
                " ***** "
        });

        // Word: OOPS
        CharacterPattern[] word = {O, O, P, S};

        String[] banner = new String[7];

        // Build banner line by line
        for (int i = 0; i < 7; i++) {
            String line = "";
            for (CharacterPattern cp : word) {
                line += cp.getPattern()[i] + "  ";
            }
            banner[i] = line;
        }

        // Print banner
        for (String line : banner) {
            System.out.println(line);
        }
    }
}