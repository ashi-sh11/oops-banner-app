package OopsBanner;

/**
 * UC-3: Modular Banner Construction
 * Demonstrates Modularity, Encapsulation, Abstraction, and DRY principle
 *
 * @author Ashish
 * @version 1.0
 */
public class UC3 {

    public static void main(String[] args) {

        String[] O1 = getOPattern();
        String[] O2 = getOPattern();
        String[] P  = getPPattern();
        String[] S  = getSPattern();

        // Fixed spacing between letters
        for (int i = 0; i < O1.length; i++) {
            System.out.println(
                    O1[i] + "   " +
                            O2[i] + "   " +
                            P[i]  + "   " +
                            S[i]
            );
        }
    }

    // Width = 8
    private static String[] getOPattern() {
        return new String[] {
                "   ***   ",
                " **   ** ",
                "**     **",
                "**     **",
                "**     **",
                "**     **",
                " **   ** ",
                "   ***   "
        };
    }

    // Width = 8
    private static String[] getPPattern() {
        return new String[] {
                " ******  ",
                "**    ** ",
                "**    ** ",
                "**    ** ",
                "******  ",
                "**      ",
                "**      ",
                "**      "
        };
    }

    // Width = 8
    private static String[] getSPattern() {
        return new String[] {
                "  *****  ",
                "**      ",
                "**      ",
                " *****  ",
                "      **",
                "      **",
                "      **",
                " *****  "
        };
    }
}
