/**
 * Code to decrypt a caesar cipher.
 *
 * @author Hari Sharma
 * @version 1.0
 */
public class Brutus{
    /**
     * Contains how frequently the letters in the english alphabet occur in order; english[0]
     * is equal to the frequency of a being 0.0855.
     */
    public static final double[] english = {
    0.0855, 0.0160, 0.0316, 0.0387, 0.1210, 0.0218, 0.0209, 0.0496, 0.0733,
    0.0022, 0.0081, 0.0421, 0.0253, 0.0717, 0.0747, 0.0207, 0.0010, 0.0633,
    0.0673, 0.0894, 0.0268, 0.0106, 0.0183, 0.0019, 0.0172, 0.0011
    };
    /**
     * Calculates how often a letter in the alphabet occurs in the input string s.
     * 
     * <p> The count method first creates an array with 26 indexs, each corresponding to
     * a letter in the alphabet. The count for a letter in the array increments for every 
     * letter found in the string.
     * 
     * @param s the inputted string
     * @return an array of size 26 with each index representing an integer value for how
     *         often a letter appears in the input string
     */
    public static int[] count(String s) {
        int[] letterCounts = new int[26];
        for (int i=0; i<s.length(); i++) {
            char c = s.charAt(i);
            if (c>='a'&&c<='z') {
                letterCounts[c-'a']++;
            } else if (c>='A' && c<='Z') {
                letterCounts[c-'A']++;
            }
        }
        return letterCounts;
    }
    /**
     * Calculates the frequency of every letter in the inputted string.
     * 
     * <p> It first counts how many times each letter ocfurs using the count(string) method
     * and then calculates the relative frequency of every letter by dividing the letter count
     * by the total number of letters within the input string.
     * 
     * @param s the inputted string.
     * @return an array of size 26, where every index represents the frequency of a letter
     *         between 1.0 and 0.0.
     */
    public static double[] frequency(String s) {
        int[] counts = count(s);
        double[] letterFreq = new double[26];
        int letters = 0;
        for (int i=0; i<counts.length;i++) {
            letters += counts[i];
        }
        if (letters>0) {
            for (int i=0;i<26;i++) {
                letterFreq[i]=(double) counts[i]/letters;
            }
        }
        return letterFreq;
    }
    /**
     * Performs a reverse Caesar Cipher in order to decrypt the string.
     * 
     * <p> Applies a reverse caesar cipher to the string to find the decrypted string.
     * it shifts upper case and lower case characters individually to maintain their cases.
     * 
     * @param shift the integer value that the letter are shifted by
     * @param s the inputted string
     * @return a new string where every letter has been shifted back by the correct number
     */
    public static String capitals(int shift, String s) {
        String capitalised = "";
        for (int i=0;i<s.length();i++) {
            char c = s.charAt(i);
            if (c>= 'a' && c<='z') {
                capitalised +=(char)(((c - 'a' - shift + 26) % 26) + 'a');
            } else if (c>= 'A' && c<='Z') {
                capitalised +=(char)(((c - 'A' - shift + 26) % 26) + 'A');
            } else {
                capitalised += c;
            }
        }
        return capitalised;
    }
    /**
     * This computes the chiSquared statistical value.
     * 
     * <p> This calculates how the calculated frequencies differ from the english letter
     * frequencies given using the formula to work out the chi squared value.
     * 
     * @param freq an array with size 26 containing the observed frequencies of the letters.
     * @param english an array with size 26 containing the expected frequencies of the english
     *                letter.
     * @return the chi squared value
     */
    public static double chiSquared(double[] freq, double[] english) {
        double chiTwo = 0.0;
        for (int i=0;i<26;i++) {
            chiTwo += Math.pow(freq[i]-english[i], 2) / english[i];
        }
        return chiTwo;
    }
    /**
     * The main method that allows for user interaction by reading a string input,
     * printing error messaged if the parameters aren't met and attempts to decrypt a caesar
     * cipher.
     * 
     * <p> This method takes the inputted encrypted string and tries every possible shift from
     * 0 -> 25 to find the best possible decryption using chi squared comparisons.
     * 
     * <p> Expected Usage:
     * <p> java Caesar "Brutus text"
     * 
     * <p> "cipher text" is the string that needs to be decrypted.
     * @param args the command line arguements. Expects one arguement: the inputted encryped
     *             string that needs to be decrypted.
     */
    public static void main(String[] args) {
        if (args.length<1) {
            System.out.println("Too few parameters!");
            System.out.println("Usage: java Brutus \"cipher text\"");
            return;
        }
        if (args.length>1) {
            System.out.println("Too many parameters!");
            System.out.println("Usage: java Brutus \"cipher text\"");
            return;
        }
        String encryption = args[0];
        double minimumChi=Double.MAX_VALUE;
        String decryption = "";
        for(int shift=0;shift<26;shift++) {
            String decrypt = capitals(shift,encryption);
            double[] freq = frequency(decrypt);
            double chiTwo = chiSquared(freq, english);
            if(chiTwo<minimumChi) {
                minimumChi = chiTwo;
                decryption = decrypt;
            }
        }

        System.out.println(decryption);
    }   
}
