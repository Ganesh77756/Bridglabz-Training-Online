import java.util.HashMap;

public class FirstRepeatingElementUsingMap {
    public static void main(String[] args) {

        int[] numbers = {4, 7, 2, 7, 9, 2, 5};

        HashMap<Integer, Integer> frequencyMap = new HashMap<>();

        for (int i = 0; i < numbers.length; i++) {

            frequencyMap.put(numbers[i],
                    frequencyMap.getOrDefault(numbers[i], 0) + 1);

            if (frequencyMap.get(numbers[i]) == 2) {
                System.out.println("First Repeat Found: "
                        + numbers[i] + " (at Position " + (i + 1) + ")");
                break;
            }
        }
    }
}