import java.util.*;
public class Bank {
    
    public static void main(String args[]) {
        BhopalBank bb = new BhopalBank();
        bb.addAccount("Ayush", 101, 5000, "Bhopal");
        bb.addAccount("Rohan", 102, 7000, "Bhopal");
        bb.addBalance(101,5000);
        bb.withdrawal(101,2000);
        //bb.deleteAccount(102);

        bb.displayAccounts();

    }
}
class BankIn{
    String branchName;
    int IFSC;
    String employee;
    private int employeeId;
    private double amountAvl;
    private double amountWithdrawal;

    ArrayList<Account> accounts = new ArrayList<>();

    void addAccount(String name, int id, int balance, String branchName) {
        Account acc = new Account(name, id, balance, branchName);
        accounts.add(acc);
        System.out.println("Account added: " + name);
    }

    void deleteAccount(int ID) {
        for(int i=0; i<accounts.size(); i++) {
            if(accounts.get(i).id==ID) {
                accounts.remove(i);
                System.out.println("Account with id:- "+ID +", deleted");
                return;
            }
        }

        System.out.println("Account with id:- "+ID +", not found");
    }

    void displayAccounts() {
        for (Account acc : accounts) {
            System.out.println(acc.name + " | " + acc.id + " | " + acc.balance);
        }
    }

    void addBalance(int Id, int amount) {
        for(int i=0; i<accounts.size(); i++) {
            if(accounts.get(i).id==Id) {
                accounts.get(i).balance += amount;
                System.out.println("Amount added succesfully to your account....");
                System.out.println("Your balance in your account is :- "+  accounts.get(i).balance);
                return;
            } else {
                System.out.println("Account not found for the given Id.....");
            }
        }
    }

    void withdrawal(int Id, int amount) {
        for(int i=0; i<accounts.size(); i++) {
            if((accounts.get(i).id==Id) && accounts.get(i).balance >= amount) {
                System.out.println("Your amount debited from your account :- "+ amount);
                accounts.get(i).balance -= amount;
                System.out.println("Amount withdrawan succesfully from your account....");
                System.out.println("Your balance in your account is :- "+  accounts.get(i).balance);
                return;
                
                
            } else {
                System.out.println("Account not found for the given Id.....");
            }
    }
}
}

class Account{
    String name;
    int id;
    int balance;
    String branchName;

    Account(String name, int id, int balance, String branchName) {
        this.name = name;
        this.id = id;
        this.balance = balance;
        this.branchName = branchName;
    }

}

class BhopalBank extends BankIn {
     BhopalBank() {
        this.branchName = "Bank of Bhopal";
        this.IFSC = 234123;
    }
}


