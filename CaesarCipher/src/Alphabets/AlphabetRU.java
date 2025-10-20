package Alphabets;

public class AlphabetRU extends Alphabet {
    public static final char[] LOWER_LETTERS = "абвгдеёжзийклмнопрстуфхцчшщъыьэюя".toCharArray();
    public static final char[] UPPER_LETTERS = "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ".toCharArray();
    public static final int LENGTH = 33;

    public AlphabetRU() {
        super(LOWER_LETTERS, UPPER_LETTERS, LENGTH);
    }
}