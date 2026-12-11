// IDOMA REINHARD
//CIS/SWE/24/008

public final class CaesarCipher {
    private static final int ALPHABET_SIZE = 26;

    private CaesarCipher() {
    }

    public static String encrypt(String text, int shift) {
        return transform(text, Math.floorMod(shift, ALPHABET_SIZE));
    }

    public static String decrypt(String text, int shift) {
        int normalizedShift = Math.floorMod(shift, ALPHABET_SIZE);
        int reverseShift = Math.floorMod(ALPHABET_SIZE - normalizedShift, ALPHABET_SIZE);
        return transform(text, reverseShift);
    }

    private static String transform(String text, int shift) {
        StringBuilder result = new StringBuilder(text.length());

        for (int i = 0; i < text.length(); i++) {
            char character = text.charAt(i);
            if (character >= 'A' && character <= 'Z') {
                result.append((char) ('A' + (character - 'A' + shift) % ALPHABET_SIZE));
            } else if (character >= 'a' && character <= 'z') {
                result.append((char) ('a' + (character - 'a' + shift) % ALPHABET_SIZE));
            } else {
                result.append(character);
            }
        }

        return result.toString();
    }
}