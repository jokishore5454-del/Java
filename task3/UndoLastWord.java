public class UndoLastWord {
    public static void main(String[] args) {
        String sentence = "Java is a powerful programming language";

        // Remove any extra spaces at the start or end
        sentence = sentence.trim();

        // Find the position of the last space
        int lastSpace = sentence.lastIndexOf(' ');

        // Print everything before the last space
        if (lastSpace != -1) {
            System.out.println(sentence.substring(0, lastSpace));
        } else {
            System.out.println("");
        }
    }
}