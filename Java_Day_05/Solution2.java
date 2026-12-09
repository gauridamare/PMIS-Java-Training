package Java_Day_05;

import java.io.*;
import java.util.*;

class Result {
    public static int secondLargest(int n, List<Integer> arr) {
        Integer largest = null;
        Integer secondLargest = null;

        for (int num : arr) {
            if (largest == null || num > largest) {
                secondLargest = largest;
                largest = num;
            } else if (num < largest &&
                       (secondLargest == null || num > secondLargest)) {
                secondLargest = num;
            }
        }

        return secondLargest == null ? -1 : secondLargest;
    }
}

public class Solution2 {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        List<Integer> arr = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            arr.add(scanner.nextInt());
        }

        int result = Result.secondLargest(n, arr);

        String outputPath = System.getenv("OUTPUT_PATH");
        if (outputPath == null) {
            System.out.println(result);
        } else {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath))) {
                writer.write(String.valueOf(result));
                writer.newLine();
            }
        }

        scanner.close();
    }
}
