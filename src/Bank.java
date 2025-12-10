import java.io.File;
import java.io.FileNotFoundException;
import java.util.Objects;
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
                accounts[numberOfAccounts] = new Account(line);
                numberOfAccounts++;
            }
            return true;
        }  catch (FileNotFoundException exception) {
            return false;
        }

    }

    public boolean accountTransactions(String line) throws FileNotFoundException {
            File file = new File (line);
            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()) { // checks each line from the CSV file to check for a valid account for a transaction
                String lineTransaction = sc.nextLine();
                String[] tokens = lineTransaction.split(",");
                String transactionType = tokens[0];
                String accountID = tokens[1];
                double transactionAmount = Double.parseDouble(tokens[2]);
                for (int j=0; j < accounts.length; j++) {
                    if (Objects.equals(accounts[j].getID(), accountID)) {
                        double accountBalance = accounts[j].getBalance();
                        if (Objects.equals(accounts[j].getType(), "savings") && transactionAmount > 350 && Objects.equals(transactionType, "withdrawal")) {
                                    // savings withdraw limit
                                    break;
                        }
                        Transaction.loadTransaction(transactionType, accountBalance, transactionAmount);
                    if (accounts[j].getID() == null);
                         break;
                    }
                }
            }
        return true;
    }


}
