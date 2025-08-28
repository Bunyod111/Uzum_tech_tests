import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextLine()) {
            System.out.println("[]");
            return;
        }
        String[] parts = sc.nextLine().trim().split("\\s+");
        if (parts.length == 1 && parts[0].isEmpty()) {
            System.out.println("[]");
            return;
        }

        int[] a = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            a[i] = Integer.parseInt(parts[i]);
        }

        int w = 0; 
        for (int i = 0; i < a.length; i++) {
            if (i == 0 || a[i] != a[i - 1]) {
                a[w] = a[i];
                w++;
            }
        }

        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < w; i++) {
            if (i > 0) sb.append(",");
            sb.append(a[i]);
        }
        sb.append("]");
        System.out.println(sb.toString());
    }
}
