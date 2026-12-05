import java.util.Scanner;

public class DuplicateDetection {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int array[] = new int[10];
      

        for (int i = 0; i < 3; i++) {
            array[i] = sc.nextInt();
            for (int j = 1; j < 3; j++) {
                if (array[i] == array[j]) {
                    System.out.println("value already exist");

                }
            }

        }

        System.out.println("The output of the ");
        for (int i = 0; i < 10; i++)
            System.out.println(array[i]);
        sc.close();
    }
}
