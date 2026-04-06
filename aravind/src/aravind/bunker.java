package aravind;

public class bunker {class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

class BankAccount {
    private double balance;

    public BankAccount(double balance) {
        this.balance = balance;
    }

   
    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount > balance) {
            throw new InsufficientBalanceException("Withdrawal failed: Insufficient balance!");
        }
        balance -= amount;
        System.out.println("Withdrawal successful! Remaining balance: " + balance);
    }
}

public class ExceptionDemo {

    
    public static void readFile(String fileName) throws IOException {
        FileReader file = new FileReader(fileName);  
        BufferedReader reader = new BufferedReader(file);
        System.out.println("First line: " + reader.readLine());
        reader.close();
    }

  
    public static void divide(int a, int b) {
        int result = a / b;  
        System.out.println("Result: " + result);
    }

    public static void main(String[] args) {

      
        BankAccount account = new BankAccount(5000);

        try {
            account.withdraw(6000);  
        } catch (InsufficientBalanceException e) {
            System.out.println("Custom Exception Caught: " + e.getMessage());
        }

       
        try {
            readFile("sample.txt");  
        } catch (IOException e) {
            System.out.println("Checked Exception Caught: " + e.getMessage());
        }

        
        try {
            divide(10, 0); 
        } catch (ArithmeticException e) {
            System.out.println("Unchecked Exception Caught: Cannot divide by zero.");
        }

        System.out.println("Program continues after handling exceptions.");
    }
}s

}
