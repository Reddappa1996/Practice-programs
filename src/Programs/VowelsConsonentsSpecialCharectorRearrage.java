package Programs;

public class VowelsConsonentsSpecialCharectorRearrage {



    private static boolean isVowel(char c) {
        char ch = Character.toLowerCase(c);
        return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u';
    }

    public static String rearrange(String s) {
        if (s == null) return null;

        StringBuilder vowels = new StringBuilder();
        StringBuilder consonants = new StringBuilder();
        StringBuilder special = new StringBuilder();

        for (char c : s.toCharArray()) {
            if (Character.isLetter(c)) {
                if (isVowel(c)) vowels.append(c);
                else consonants.append(c);
            } else {
                special.append(c); // digits, spaces, punctuation
            }
        }
        return vowels.append(consonants).append(special).toString();
    }

    public static void main(String[] args) {
        String input = "aB#c1De!fO";
        System.out.println(rearrange(input)); // a e O (vowels) then consonants then specials
    }

}
