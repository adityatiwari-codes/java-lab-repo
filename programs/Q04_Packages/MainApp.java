import transaction.Account;
import reports.TransactionReport;

public class MainApp {
    public static void main(String[] args) {
        Account acc = new Account("ACC10025", 5000.00);
        TransactionReport report = new TransactionReport();

        report.generateReport(acc);
        acc.deposit(2500.00);
        acc.withdraw(1200.00);
        acc.withdraw(10000.00);
        report.generateReport(acc);
    }
}
