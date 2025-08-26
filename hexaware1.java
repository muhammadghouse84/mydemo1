import java.util.*;

public class hexaware1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        scanner.nextLine();

        String inputLine = scanner.nextLine();
        String[] words = inputLine.split(" ");

        String result = "";
        int maxOddLength = 0;

        for (String word : words) {
            int length = word.length();
            if (length % 2 != 0 && length > maxOddLength) {
                maxOddLength = length;
                result = word;
            }
        }
        if (maxOddLength == 0) {
            System.out.println("Better luck next time");
        } else {
            System.out.println(result);
        }

    }
}
