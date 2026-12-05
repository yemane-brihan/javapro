import java.util.Scanner;

public class Bool {
    public static void main(String[] args) {
        Scanner sc = new  Scanner(System.in);
        int input = sc.nextInt();
        boolean value =(input ==1)?true :false;
        System.out.print(value);
        sc.close();
    }
}
