import java.util.*;

public class Problem4 {

    public static Map<Integer, Integer> countMultiples(int[] arr) {
        Map<Integer, Integer> map = new LinkedHashMap<>();
        
        for (int i = 1; i <= 9; i++) {
            map.put(i, 0);
        }

        for (int num : arr) {
            for (int div = 1; div <= 9; div++) {
                if (num % div == 0) {
                    map.put(div, map.get(div) + 1);
                }
            }
        }

        return map;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("Enter numbers separated by spaces (type 'quit' to exit): ");
            String line = sc.nextLine().trim();

            if (line.equalsIgnoreCase("quit")) {
                break;
            }

            if (line.isEmpty()) {
                System.out.println("Please enter at least one number.\n");
                continue;
            }

            try {
                String[] parts = line.split("\\s+");
                int[] nums = new int[parts.length];

                for (int i = 0; i < parts.length; i++) {
                    nums[i] = Integer.parseInt(parts[i]);
                }

                Map<Integer, Integer> result = countMultiples(nums);

                System.out.print("Output: {");
                int i = 1;
                for (Map.Entry<Integer, Integer> entry : result.entrySet()) {
                    System.out.print(entry.getKey() + ": " + entry.getValue());
                    if (i < 9) System.out.print(", ");
                    i++;
                }
                System.out.println("}\n");

            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter only integers.\n");
            }
        }

        sc.close();
    }
}
