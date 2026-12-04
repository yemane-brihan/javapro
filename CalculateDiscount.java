import java.util.Scanner;

public class CalculateDiscount {
    boolean isWeekend;
    boolean isMember;
    int age = 10;
    double basePrice = 100.0;
    double totalprice;

    void discount(boolean isMember,boolean isWeekend) {
        double memberDiscountprice =0;
        double ageDiscount =0;
        double weekendFee =0;
          if (isMember) {
             memberDiscountprice = basePrice*0.1;
        }
     
      

        if (age < 12) {
            ageDiscount =  basePrice * 0.5;
         

        } else if (age >= 12 && age < 18) {
           ageDiscount=basePrice * 0.25;

        }
        else if (age >=18 && age <=59) {
            ageDiscount = basePrice;
        }
        else{
            ageDiscount = basePrice*0.4;
        }

           if (isWeekend) {
            weekendFee = basePrice*0.2;
        }
        totalprice = basePrice -(ageDiscount + memberDiscountprice) +weekendFee;
           System.out.println(totalprice);

    }


    public static void main(String[] args) {
        CalculateDiscount cd = new CalculateDiscount();
        cd.basePrice = 1000;
       

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter age");
        int age = sc.nextInt();
        cd.age =age;

         System.out.println("Are you member? Yes Enter 1 ,no Enter 0");
        int input = sc.nextInt();
       boolean member = (input==1) ?true:false;

        System.out.println("Is you Weekend? Yes Enter 1 ,no Enter 0");
        input = sc.nextInt();
        boolean weekend = (input ==1)?true:false;

        
        cd.discount(member,weekend);
        sc.close();

    }
}

