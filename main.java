public class Main {
    public static void main(String[] args) {
        
        BankAccount savingsAcc = new BankAccount("ACC-2001", "Amina Ochieng", "Savings", 15000.00);
        BankAccount currentAcc = new BankAccount("ACC-2002", "Amina Ochieng", "Current"); // Same holder, different account number
        BankAccount defaultAcc = new BankAccount();
   
        defaultAcc.setAccountNumber("ACC-2003");
        defaultAcc.setAccountHolder("David Kamau");
        defaultAcc.setAccountType("Savings");

        System.out.println("Savings Holder : " + savingsAcc.getAccountHolder() + " (" + savingsAcc.getAccountNumber() + ")");
        System.out.println("Current Holder : " + currentAcc.getAccountHolder() + " (" + currentAcc.getAccountNumber() + ")");
        System.out.println("Default Balance: " + defaultAcc.getBalance());
        System.out.println();

        
        savingsAcc.deposit(5000.00);
        savingsAcc.withdraw(3500.00);
        currentAcc.deposit(10000.00);
        currentAcc.withdraw(2500.00);
        defaultAcc.deposit(4000.00);
        System.out.println();
        
        savingsAcc.deposit(-500.00);      
        savingsAcc.deposit(0.0);          
        currentAcc.withdraw(-150.00);     
        currentAcc.withdraw(50000.00);    
        System.out.println();


        savingsAcc.displayAccountDetails();
        currentAcc.displayAccountDetails();
        defaultAcc.displayAccountDetails();
    }
}