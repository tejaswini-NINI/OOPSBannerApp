package org.example;

/**
 * OOPSBannerApp
 *
 * This program prints "OOPS" as a banner using
 * inline array initialization and String.join().
 *
 * @author
 * @version 1.0
 */
public class OOPSBannerApp {

    public static void main(String[] args) {

        // Inline array initialization with String.join()
        String[] banner = {
                String.join("", " *****    *****    *****    ***** "),
                String.join("", "*     *  *     *  *     *  *     "),
                String.join("", "*     *  *     *  *     *  *     "),
                String.join("", "*     *  *     *  *****    ***** "),
                String.join("", "*     *  *     *  *             *"),
                String.join("", "*     *  *     *  *             *"),
                String.join("", " *****    *****    *       ***** ")
        };

        // Loop to print banner
        for (String line : banner) {
            System.out.println(line);
        }
    }
}
