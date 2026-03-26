package org.example;

import java.util.HashMap;
import java.util.Map;

/**
 * OOPSBannerApp
 *
 * Prints "OOPS" banner using Map for character patterns
 * and a reusable render function.
 *
 * @author
 * @version 2.0
 */
public class UC8 {

    // Render function
    public static void renderBanner(String word, Map<Character, String[]> patterns) {

        int height = 7;

        for (int i = 0; i < height; i++) {

            StringBuilder line = new StringBuilder();

            for (char ch : word.toCharArray()) {
                String[] pattern = patterns.get(ch);

                if (pattern != null) {
                    line.append(pattern[i]).append("  ");
                } else {
                    line.append("       ").append("  "); // fallback spacing
                }
            }

            System.out.println(line);
        }
    }

    public static void main(String[] args) {

        // Create map
        Map<Character, String[]> patterns = new HashMap<>();

        // Store patterns
        patterns.put('O', new String[] {
                " ***** ",
                "*     *",
                "*     *",
                "*     *",
                "*     *",
                "*     *",
                " ***** "
        });

        patterns.put('P', new String[] {
                " ***** ",
                "*     *",
                "*     *",
                " ***** ",
                "*      ",
                "*      ",
                "*      "
        });

        patterns.put('S', new String[] {
                " ***** ",
                "*      ",
                "*      ",
                " ***** ",
                "      *",
                "      *",
                " ***** "
        });

        // Word to display
        String word = "OOPS";

        // Call render function
        renderBanner(word, patterns);
    }
}