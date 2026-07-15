package com.expense;
import java.util.ArrayList;
public class Wallet {
    private ArrayList<Expense> expenses = new ArrayList<>();

    public void addExpense(String description, double amount) {
        Expense exp=new Expense(description,amount);
        expenses.add(exp);
    }

    public double gettotal(){
        double total=0;
        for(Expense exp : expenses){
            total=total+exp.getAmount();
        }
        return total;
    }
}
