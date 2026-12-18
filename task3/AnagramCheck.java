
import java.util.Arrays;

public class AnagramCheck {
    public static void main(String[] args) {
        String s1 = "Dormitory";
        String s2 = "Dirty room";

        // Remove spaces and convert to lowercase
        s1 = s1.replace(" ", "").toLowerCase();
        s2 = s2.replace(" ", "").toLowerCase();

        // Convert strings to character arrays and sort them
        char[] arr1 = s1.toCharArray();
        char[] arr2 = s2.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        // Compare the sorted arrays
        if (Arrays.equals(arr1, arr2)) {
            System.out.println("Both sentences are Anagrams");
        } else {
            System.out.println("Both sentences are not Anagrams");
        }
    }
}