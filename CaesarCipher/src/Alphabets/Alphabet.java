package Alphabets;

public class Alphabet {
    private char[] lowerLetters;
    private char[] upperLetters;
    private int length;

    public Alphabet(char[] lowerLetters, char[] upperLetters, int length) {
        this.lowerLetters = lowerLetters;
        this.upperLetters = upperLetters;
        this.length = length;
    }

    public char shift(char letter, int step) {
        step = step % length;

        if (step < 0) {
            step = length + step;
        }

        if (Character.isLowerCase(letter)) {
            return lowerLetters[(findLetter(letter, lowerLetters) + step) % length];
        } else {
            return upperLetters[(findLetter(letter, upperLetters) + step) % length];
        }
    }

    public int findLetter(char letter, char[] letters) {
        int indexLetter = 0;

        for (int i = 0; i < length; i++) {
            if (letter == letters[i]) {
                indexLetter = i;
                break;
            }
        }

        return indexLetter;
    }
}