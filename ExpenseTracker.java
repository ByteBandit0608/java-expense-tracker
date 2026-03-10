import java.util.*;

public class ExpenseTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Double> expenses = new ArrayList<>();

        while(true){

            System.out.println("\n1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Total Spending");
            System.out.println("4. Exit");

            int choice = sc.nextInt();

            if(choice == 1){
                System.out.print("Enter expense amount: ");
                double amount = sc.nextDouble();
                expenses.add(amount);
            }

            else if(choice == 2){
                System.out.println("Expenses:");
                for(double e : expenses){
                    System.out.println(e);
                }
            }

            else if(choice == 3){
                double total = 0;

                for(double e : expenses){
                    total += e;
                }

                System.out.println("Total Spending: " + total);
            }

            else if(choice == 4){
                break;
            }
        }
    }
}
