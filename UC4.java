package OopsBanner;

public class UC4
{
    public static class CharacterPatternMap {
        private char character;
        private String[] pattern;
        public CharacterPatternMap(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }
        public char getCharacter() { return character; }
        public String[] getPattern() { return pattern; }
    }
    private static String[] getOPattern() {
        return new String[]{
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

    private static String[] getPPattern() {
        return new String[]{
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

    // Utility method for S pattern
    private static String[] getSPattern() {
        return new String[]{
                "  ***** ",
                "**      ",
                "**      ",
                " *****  ",
                "      **",
                "      **",
                "      **",
                " *****  "
        };
    }


    private static String[] getCharacterPattern(CharacterPatternMap[] maps, char ch) {
        for (CharacterPatternMap map : maps) {
            if (map.getCharacter() == ch) {
                return map.getPattern();
            }
        }
        return new String[0];
    }

    public static void main(String[] args) {
        CharacterPatternMap[] characters = {
                new CharacterPatternMap('O', getOPattern()),
                new CharacterPatternMap('P', getPPattern()),
                new CharacterPatternMap('S', getSPattern())
        };

        String[] O1 = getCharacterPattern(characters, 'O');
        String[] O2 = getCharacterPattern(characters, 'O');
        String[] P  = getCharacterPattern(characters, 'P');
        String[] S  = getCharacterPattern(characters, 'S');

        for (int i = 0; i < O1.length; i++) {
            System.out.println(
                    O1[i] + "   " + O2[i] + "   " + P[i]  + "   " +S[i]
            );
        }
    }
}