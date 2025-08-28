import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextLine()) return;
        String line = sc.nextLine();        
        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();               

        String[] words = line.toLowerCase().split("\\W+");

        Map<String, Integer> freq = new HashMap<>();
        for (String w : words) {
            if (w.isEmpty()) continue;
            freq.put(w, freq.getOrDefault(w, 0) + 1);
        }

        boolean printed = false;
        for (Map.Entry<String,Integer> e : freq.entrySet()) {
            if (e.getValue() == n) {
                System.out.println(e.getKey());
                printed = true;
            }
        }
        if (!printed) {
            System.out.println("-");
        }
    }
}
