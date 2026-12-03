import java.util.Scanner;

public class Calculator {

    void add(double firstNum, double secondNum) {
        System.out.println("The result of two numbers is:" + (firstNum + secondNum));

    }

    void substract(double firstNum, double secondNum) {
        System.out.println("the differece of two number is :" + (firstNum - secondNum));
    }

    void multiply(double firstNum, double secondNum) {
        System.out.println("The result of the number is: " + (firstNum * secondNum));
    }

    void divide(double firstNum, double secondNum) {
        if (secondNum == 0)
            throw new ArithmeticException("can not divide by zero");

        else
            System.out.println("The divisionfo those numbers is :" + (firstNum / secondNum));
    }

    void percentage(double firstNum, double secondNum) {
        System.out.println("The persontage of the first number is :" + (firstNum / secondNum * 100));

    }

    void remainder(double firstNum, double secondNum) {
        System.out.println("The module of the numbers is :" + (firstNum % secondNum));
    }

    void showMessage(

    ) {
        System.out.println("1.Add");
        System.out.println("2.Substrucrt");
        System.out.println("3.Multiple");

        System.out.print("4.divide");
        System.out.println("5.persentage");
        System.out.println("6.remainder");
    }

    void showMenu(int choice, double firstNum, double secondNum) {
       
        switch (choice) {
            case 1:
                add(firstNum, secondNum);
                break;
            case 2:
                substract(firstNum, secondNum);
                break;
            case 3:
                multiply(firstNum, secondNum);
                break;
            case 4:
                divide(firstNum, secondNum);
                break;
            case 5:
                percentage(firstNum, secondNum);
                break;
            case 6:
                remainder(firstNum, secondNum);
            default:
                break;
        }
    }

    public static void main(String[] args) {

        Calculator cl = new Calculator();
        cl.showMessage();

        Scanner sc = new Scanner(System.in);
         System.out.println("Enter to want to perform  ");
        int choice = sc.nextInt();
        if(choice<1|| choice>6) System.out.println("please enter between the bound");
        
        System.out.println("Enter the first num");
        double fn = sc.nextDouble();
        System.out.println("Enter the second num");
        double sn = sc.nextDouble();

        cl.showMenu(choice, fn, sn);
        sc.close();
    }
}
