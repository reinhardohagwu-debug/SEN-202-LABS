// IDOMA REINHARD
//CIS/SWE/24/008

public final class CaesarCipherTest {
    public static void main(String[] args) {
        check(CaesarCipher.encrypt("Hello, World!", 3).equals("Khoor, Zruog!"),
                "encryption should preserve case and punctuation");
        check(CaesarCipher.decrypt("Khoor, Zruog!", 3).equals("Hello, World!"),
                "decryption should restore the original text");
        check(CaesarCipher.encrypt("Az za!", 1).equals("Ba ab!"),
                "letters should wrap around at the end of the alphabet");
        check(CaesarCipher.encrypt("Abc", -1).equals("Zab"),
                "negative shifts should work");
        check(CaesarCipher.encrypt("Abc", 26).equals("Abc"),
                "a full alphabet shift should leave letters unchanged");
        check(CaesarCipher.encrypt("Abc", Integer.MIN_VALUE)
                        .equals(CaesarCipher.encrypt("Abc", Math.floorMod(Integer.MIN_VALUE, 26))),
                "extreme shifts should be normalized safely");
        check(CaesarCipher.encrypt("123 !? é", 5).equals("123 !? é"),
                "non-ASCII letters and other non-English characters should be unchanged");

        System.out.println("All CaesarCipher tests passed.");
    }

    private static void check(boolean condition, String description) {
        if (!condition) {
            throw new AssertionError(description);
        }
    }
}