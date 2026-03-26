package org.example;

/**
 * OOPSBannerApp
 *
 * This program prints "OOPS" as a banner using
 * a String array and a loop.
 *
 * @author
 * @version 1.0
 */
public class UC4 {

    public static void main(String[] args) {

        // Store banner lines in an array
        String[] banner = {
                " *****    *****    *****    ***** ",
                "*     *  *     *  *     *  *     ",
                "*     *  *     *  *     *  *     ",
                "*     *  *     *  *****    ***** ",
                "*     *  *     *  *             *",
                "*     *  *     *  *             *",
                " *****    *****    *       ***** "
        };

        // Loop to print each line
        for (String line : banner) {
            System.out.println(line);
        }
    }
}
