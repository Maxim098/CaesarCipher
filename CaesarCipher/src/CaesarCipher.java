import Alphabets.Alphabet;

public class CaesarCipher {
    public static String encrypt(Alphabet alphabet, String text, int key) {
        return shift(alphabet, text, key);
    }

    public static String decrypt(Alphabet alphabet, String text, int key) {
        return shift(alphabet, text, -key);
    }

    private static String shift(Alphabet alphabet, String text, int key) {
        StringBuilder result = new StringBuilder();

        for (char character : text.toCharArray()) {
            if (Character.isLetter(character)) {
                result.append(alphabet.shift(character, key));
            } else {
                result.append(character);
            }
        }

        return result.toString();
    }
}