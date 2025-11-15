public class ReverseWords {

    public static String reverseWords(String input) {
        String[] words = input.split(" ");
        String result = "";

        for (int i = words.length - 1; i >= 0; i--) {
            result += words[i];
            if (i != 0) result += " ";
        }

        return result;
    }

    public static void main(String[] args) {
        String s = "This is a Round2 Interview";
        System.out.println(reverseWords(s));
    }
}
