import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Bank  {
    public Account[] accounts;
    int numberOfAccounts = 0;
    public Bank () throws FileNotFoundException {
        accounts = new Account[10000];
    }
    public int getNumberOfAccounts() {
        return numberOfAccounts;
    }

    // load accounts from a CSV file
    public boolean loadAccounts(String filename){
        File file = new File(filename);
        try {
            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()) { // checks each line from the CSV file to load an account
                String line = sc.nextLine();
                Account acct = Account.fromCSV(line); // calls Account class
                if (acct != null) { // checks if the Account is valid
                    numberOfAccounts++;
                    addAccount(acct);
                }
            }
            return true;
        }  catch (FileNotFoundException exception) {
            return false;
        }

    }

    // add an account to the accounts array
    public boolean addAccount(Account acct) {
        accounts[numberOfAccounts] = acct;
   //  System.out.print("Added account information: " + accounts[numberOfAccounts]);
        return false;
    }
// change transaction to look like the loadAccount
    public boolean accountTransactions(String line) throws FileNotFoundException {
        for (int i=0; i < accounts.length; i++) {

            File file = new File (line);
            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()) { // checks each line from the CSV file to check for a valid account for a transaction
                String lineTransaction = sc.nextLine();
                String[] tokens = line.split(",");
                String accountID = tokens[0];

            }
            Transaction.loadTransaction(line);
        }
        return false;
    }


}
