import java.util.Scanner;

public class DuplicateDetection {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int array[] = new int[10];

        for (int i = 0; i < array.length; i++) {
            array[i] = sc.nextInt();

        }
        boolean isDuplicated = false;
        int duplicate = 0;

        for (int i = 0; i < array.length - 1; i++) {
            int count = 0;
            isDuplicated = false;
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] == array[j]) {
                    count++;
                    isDuplicated = true;
                    duplicate = array[j];

                    break;
                }
            }

            if (isDuplicated) {
                System.out.println(duplicate + "found " + count + " times");

            } else
                System.out.println("No duplicate");
        }

        sc.close();
    }
}
