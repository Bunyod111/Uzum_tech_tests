import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextLine()) return;
        String[] parts = sc.nextLine().trim().split("\\s+");
        int[] a = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            if (!parts[i].isEmpty())
                a[i] = Integer.parseInt(parts[i]);
        }
        if (!sc.hasNextInt()) return;
        int target = sc.nextInt();

        int l = 0, r = a.length - 1;
        boolean found = false;

        while (l < r) {
            int sum = a[l] + a[r];
            if (sum == target) {
                System.out.println(a[l] + "+" + a[r] + " = " + target);
                found = true;
                break; 
            } else if (sum < target) {
                l++;
            } else {
                r--;
            }
        }

        if (!found) {
            System.out.println("No pair");
        }
    }
}
