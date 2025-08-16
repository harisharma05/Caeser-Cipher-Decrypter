/**
 * A Caesar Cipher to encrypt a String
 *
 * @author Hari Sharma
 * @version 1.0
 */
public class Caesar {
    /**
     * Shifts the current letter in the alphabet by a certain integer value and loops 
     * around the alphabet for numbers greater than 16 and less then 0.
     * 
     * <p> This method allows for the letters to maintain their upper/lower cases and
     * calculates the new letter between the letter 'a', the char given in the input and 
     * the shift that char would have.
     * 
     * @param shift the number of shift positions to apply on the character. 
     * @param c the letter that gets shifted.
     * @return the shifted letter || the original character/symbol if it's not a letter.
     */
    public static char rotate(int shift, char c) {
        if (Character.isLowerCase(c)) {
            return (char) ('a'+((c-'a'+shift)+26)%26);
        } else if (Character.isUpperCase(c)) {
            return (char) ('A'+((c-'A'+shift)+26)%26);
        } else {
            return c;
        }
    }
    /**
     * Creates a new string containing all shifted characters.
     * 
     * <p> This is done by making an empty string and then iterating incremently from
     * the first character to the last character in the string s. After every iteration,
     * the current character is appended to rotateString.
     * 
     * @param shift the number of shift positions to apply on the character.
     * @param s the input string that it going to be shifted.
     * @return a new string that has every charactet shifted.
     */
    public static String rotate(int shift, String s) {
        int length = s.length();
        String rotateString = "";
        for (int i=0; i<length; i++) {
            char c = s.charAt(i);
            rotateString += rotate(shift,c);
        }
        return rotateString;
    }
    /**
     * The main method that allows for user interaction by reading a string input,
     * printing error messaged if the parameters aren't met and the shifted string.
     * 
     * <p> Prompts the user to enter a string, then check if the correct number of
     * paramaters are entered.
     * 
     * <p> Expected Usage:
     * <p> java Caesar n "cipher text"
     * <p> where n is the number of places to be shifted.
     * <p> "cipher text" is the string that needs to be shifted.
     * @param args the command line arguements. Needs exactly 2 arguements, an integer
     *             value for the shift and an inputted string to be shifted.
     */
    public static void main(String[] args) {
        if (args.length<2) {
            System.out.println("Too few parameters!");
            System.out.println("Usage: java Caesar n \"cipher text\"");
            return;
        }
        if (args.length>2) {
            System.out.println("Too many parameters!");
            System.out.println("Usage: java Caesar n \"cipher text\"");
            return;
        }
        int shift = Integer.parseInt(args[0]);
        String string = args[1];
        System.out.println(rotate(shift, string));
    }
}
