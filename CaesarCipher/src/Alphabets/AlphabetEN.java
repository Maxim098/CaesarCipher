package Alphabets;

public class AlphabetEN extends Alphabet {
    public static final char[] LOWER_LETTERS = "abcdefghijklmnopqrstuvwxyz".toCharArray();
    public static final char[] UPPER_LETTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
    public static final int LENGTH = 26;

    public AlphabetEN() {
        super(LOWER_LETTERS, UPPER_LETTERS, LENGTH);
    }
}