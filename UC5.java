package OopsBanner;
import java.util.HashMap;
import java.util.Map;
public class UC5 {
    private static Map<Character, String[]> buildCharacterPatternMap() {

        Map<Character, String[]> patternMap = new HashMap<>();

        patternMap.put('O', new String[]{
                "   ***   ",
                " **   ** ",
                "**     **",
                "**     **",
                "**     **",
                "**     **",
                " **   ** ",
                "   ***   "
        });

        patternMap.put('P', new String[]{
                " ******  ",
                "**    ** ",
                "**    ** ",
                "**    ** ",
                "******  ",
                "**      ",
                "**      ",
                "**      "
        });

        patternMap.put('S', new String[]{
                " *****  ",
                "**      ",
                "**      ",
                " *****  ",
                "      **",
                "      **",
                "      **",
                " *****  "
        });

        return patternMap;
    }
    private static void renderBanner(String word, Map<Character, String[]> map) {

        int height = map.get(word.charAt(0)).length;

        // Outer loop → rows
        for (int row = 0; row < height; row++) {

            StringBuilder line = new StringBuilder();

            // Inner loop → characters
            for (char ch : word.toCharArray()) {
                line.append(map.get(ch)[row]).append("   ");
            }

            System.out.println(line.toString());
        }
    }
    public static void main(String[] args) {

        Map<Character, String[]> patternMap = buildCharacterPatternMap();

        renderBanner("OOPS", patternMap);
    }

}
