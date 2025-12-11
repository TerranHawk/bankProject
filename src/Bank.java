import java.io.File;
import java.io.FileNotFoundException;
import java.util.Objects;
import java.util.Scanner;

public class Bank  {
    public Account[] accounts;
    private Audit audit;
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
                String[] tokens = line.split(",");
                Account account = new Account(tokens[0], tokens[1], tokens[2], tokens[3]);
                if (searchAccount(tokens[1]) != null) {
                    Audit.write(account, " is assigned to an already used ID");
                }
                else {
                    addAccount(account);
                }

            }
            return true;
        }  catch (FileNotFoundException exception) {
            return false;
        }

    }
    public void addAccount(Account account) {
        accounts[numberOfAccounts] = account;
        numberOfAccounts++;
    }

    public Account searchAccount(String accountID) {
        for (int i=0; i < numberOfAccounts; i++) {
            if (Objects.equals(accounts[i].getID(), accountID)) {
                return accounts[i];
                }
            }
        return null; // returns -1 if no account exists
    }
    public boolean accountTransactions(String line) throws FileNotFoundException {
            File file = new File (line);
            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()) { // checks each line from the CSV file to check for a valid account for a transaction
                String lineTransaction = sc.nextLine();
                String[] tokens = lineTransaction.split(",");
                String accountID = tokens[1];
                Account acct = (searchAccount(accountID));
                if (acct != null) {
                    new Transaction(lineTransaction, acct);
                }
                else {
                    Audit.write(null, "! No account exist.");
                }
            }
        return true;
    }


}
