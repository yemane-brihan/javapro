import  java.util.Scanner;

public class ExpenseTracker {
    private double balance;
    private double income;
    private double expense;


    public ExpenseTracker(){
   
    }


    // double getBalance(){
    //     return balance;
    // }

    // void setIncome(double income){
    //     income += this.income;
    // }

    // void  setExpense (double expense){
    //    expense += this.expense; 
    // }
    public static void main(String[] args) {
       ExpenseTracker et = new ExpenseTracker();

        Scanner input = new Scanner(System.in);
        System.out.println("please enter your income");
        
      et.income= input.nextDouble();
     System.out.println("please inter your expense");
     et.expense =input.nextDouble();
     et.balance = et.income - et.expense;
     System.out.print(et.balance);
     input.close();
     
    }

}
