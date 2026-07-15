import com.expense.Wallet;
public class Main {
    public static void main(String[] args) {
        Wallet wallet=new Wallet();
        wallet.addExpense("Lunch", 10.50);
        wallet.addExpense("Dinner", 15.00);
        System.out.println("Total expenses: " + wallet.gettotal());
    }
}
