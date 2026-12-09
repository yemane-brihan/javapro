import java.util.Scanner;

public class ATM {
    private double balance = 1000;

    void displayMenu() {
        System.out.println("===== ATM MENU =====");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");
    }

    void checkBalance() {
        System.out.println("Your balance is: " + balance);
    }

    void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid input");
        } else {
            balance += amount;
            System.out.println("Deposit successful.");

            System.out.println("Current balance: " + balance);
        }
    }

    void withdraw(double amount) {
        if (amount > balance || amount<=0) {
            System.out.println("Insufficient funds.");
            return ;
        } else {
          
            balance -= amount;
            System.out.println("Withdrawal successful.");
            System.out.println("current balance: " + balance);
        }
    }

  
    public static void main(String[] args) {
        ATM atm = new ATM();
        Scanner sc = new Scanner(System.in);

        int choice=0;

        do {
            atm.displayMenu();
            System.out.print("Enter your choice: ");
        if(sc.hasNextInt()){
              choice = sc.nextInt();

        }
          else{
            System.out.println("Please enter interget");
            sc.nextInt();
          }

            switch (choice) {
                case 1:
                    atm.checkBalance();
                    break;

                case 2:
                    System.out.print("Enter deposit amount: ");
                    double depositAmount = sc.nextDouble();
                    atm.deposit(depositAmount);
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmount = sc.nextDouble();
                    atm.withdraw(withdrawAmount);
                    break;

                case 4:
                    System.out.println("Thank you for using ATM.");
                    break;

                default:
                    System.out.println("Please enter a valid option.");
            }

        } while (choice != 4);

        sc.close();
    }
}