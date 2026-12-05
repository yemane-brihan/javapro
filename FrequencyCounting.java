import java.util.Scanner;

public class FrequencyCounting {
    public static void main(String[] args) {
        int target = 0;
        int count = 0;
        int array[] = { 1, 2, 2, 2, 3, 4, 5 };
        System.out.println("Enter target ");

        Scanner sc = new Scanner(System.in);
        target = sc.nextInt();
        for (int i = 0; i < array.length; i++) {
            if (target == array[i]) {
                count++;
            }

        }
        if (count == 0) {
            System.out.println("Not found in the list");
        } else
            System.out.println(target + " found " + count + " times");
        sc.close();
    }
}
