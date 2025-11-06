import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Transaction {
    public static Transaction[] loadTransaction(String line) throws FileNotFoundException {
        String[] tokens = line.split(",");
        Transaction newTr = null;
        if (tokens[0].equals("deposit")) {
            newTr = Deposit.fromCSV(line);
        } else if (tokens[0].equals("withdraw")) {
            newTr = Withdraw.fromCSV(line);
        } else if (tokens[0].equals("transfer")) {
            newTr = Transfer.fromCSV(line);
        }

        return new Transaction[0];
    }
}
