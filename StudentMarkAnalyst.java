import java.util.Scanner;

public class StudentMarkAnalyst {

    Scanner sc = new Scanner(System.in);
    double array[] = new double[10];

    void teacher() {
        double mark =0;
        System.out.println("Please Enter Studen's Mark");

        for (int i = 0; i < 10; i++) {
            mark = sc.nextDouble();
              if(mark< 1||mark>100){
                        System.out.println("Invalid value");
                        i--;
                    }
                    else{
                        array[i] =mark;
                    }

        }

        System.out.println("1.To See Statstice Press 1");
        int key = sc.nextInt();

        switch (key) {
            case 1:
                double max = array[0];
                double min =array[0];
                double average = 0;
                double sum =0;

                for (int i = 0; i < 10; i++) {
                  
                    sum += array[i];
                    System.out.println(array[i]);
            
                    if (array[i] < min) {
                        min = array[i];
                    }
                    if (array[i] > max) {
                        max = array[i];
                    }

                }
                average = sum/10;
                System.out.println("MAx Mark is:" + max);
                System.out.println("Min Mark is:" + min);
                System.out.println("Average is " + average);
                break;

            default:
                System.out.println("Invalid Input");
        }

    }

    void student() {
        System.out.println("Please Enter Your Id To See Your Result");
        int id = sc.nextInt();
        if (id < 1 || id > 10) {
            System.out.println("Enter in Bound");
        } else
            System.out.println("Your Result is " + array[id - 1]);

    }

    void showMenu() {

        System.out.println("What is Your role");
        System.out.println("1. Teacher ");
        System.out.println("2. Student");
        int key = sc.nextInt();

        if (key == 1) {
            teacher();
        }
        if (key == 2) {
            student();
        }

    }

    public static void main(String[] args) {
        StudentMarkAnalyst st = new StudentMarkAnalyst();
        int count =0;
      while (count<3) {
         st.showMenu();
         count++;
        
      } 
  

    }
}
