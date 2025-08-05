import java.util.*;

//Abstract base class
abstract class BankAccount{
    protected String accountHolder;
    protected int accountNumber;
    protected double balance;
    protected String password;

    public BankAccount(String accountHolder,int accountNumber,double balance,String password){
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.password = password;
    }
    public abstract void deposit(double amount);

    public abstract void withdraw(double amount);

    public void displayDetails(){
        System.out.println("----- Account Details -----");
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: Rs" + balance);
    }

    public int getAccountNumber(){
        return accountNumber;
    }
    public boolean authenticate(String pass){
        return password.equals(pass);
    }

    public void transfer(BankAccount reciever, double amount){
        if(amount>0 && balance>=amount ){
            balance-=amount;
            reciever.balance+=amount;
            System.out.println("₹" + amount + " transferred successfully to Account " + reciever.accountNumber);
        }else{
            System.out.println("Insufficient funds or invalid amount.");
        }
    }

    public double getBalance(){
        return balance;
    }

    public String getHolderName(){
        return accountHolder;
    }
}

class SavingsAccount extends BankAccount{
    public SavingsAccount(String holder,int accNum, double balance, String password){
        super(holder,accNum,balance,password);
    }
    public void deposit(double amount){
        if(amount > 0){
            balance+=amount;
            System.out.println("₹" + amount + " deposited.");
        }
    }
    public void withdraw(double amount){
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            System.out.println("₹" + amount + " withdrawn.");
        } else {
            System.out.println("Insufficient balance.");
        }
    }
}

class CurrentAccount extends BankAccount{
    private double overdraftLimit = 10000;
    public CurrentAccount(String holder, int accNum, double balance, String password){
        super(holder, accNum, balance, password);
    }
    public void deposit(double amount) {
    if (amount > 0) {
        balance += amount;
        System.out.println("₹" + amount + " deposited.");
        }
    }
    public void withdraw(double amount) {
    if (amount > 0 && balance + overdraftLimit >= amount) {
            balance -= amount;
            System.out.println("₹" + amount + " withdrawn (Overdraft applied if needed).");
        } else {
            System.out.println("Overdraft limit exceeded.");
        }
    }
}


public class EnhancedBankingSystem {
    static Scanner sc = new Scanner(System.in);
    static Map<Integer, BankAccount> accounts = new HashMap<>();
    static int nextAccountNumber = 1000;

    public static void main(String [] args){
        int choice;
        do{
            System.out.println("\n===== BANK SYSTEM MENU =====");
            System.out.println("1. Create Account");
            System.out.println("2. Login");
            System.out.println("3. Admin Login");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice=sc.nextInt();
            sc.nextLine();

            switch(choice){
                case 1:
                    createAccount();
                    break;
                case 2:
                    login();
                    break;
                case 3:
                    adminLogin();
                    break;
                case 4:
                    System.out.println("Thanks for using our system.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }while(choice != 4);
    }
    public static  void createAccount(){
        System.out.println("Enter name");
        String name=sc.nextLine();
        System.out.println("Set password");
        String password=sc.nextLine();
        System.out.println("Initial deposit: ₹");
        double deposit=sc.nextDouble();
        sc.nextLine();

        System.out.println("choose an account type (1. Savings account 2.Current account): ");
        int type = sc.nextInt();
        sc.nextLine();

        int accNum = nextAccountNumber++;
        BankAccount acc= null;

        if(type==1){
            acc=new SavingsAccount(name, accNum, deposit, password);
        }else if(type == 2){
            acc = new CurrentAccount(name, accNum, deposit, password);
        }else{
            System.out.println("Invalid account type");
            return;
        }

        accounts.put(accNum,acc);
        System.out.println("Account created successfully. Your account number is: " + accNum);
    }

    public static void login(){
        System.out.println("Enter account number:");
        int accNum= sc.nextInt();
        sc.nextLine();
        System.out.println("Enter password");
        String pass=sc.nextLine();
        BankAccount acc = accounts.get(accNum);

        if(acc != null && acc.authenticate(pass)){
            System.out.println("Login successful");
            accountMenu(acc);
        }else{
            System.out.println("Invalid credentials.");
        }
    }

    public static void accountMenu(BankAccount acc){
        int choice;
        do{
            System.out.println("\n---- Account Menu ----");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Display Details");
            System.out.println("4. Transfer Money");
            System.out.println("5. Check Balance");
            System.out.println("6. Logout");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch(choice){
                case 1:
                    System.out.println("Enter deposit amount: ₹");
                    double dep = sc.nextDouble();
                    sc.nextLine();
                    acc.deposit(dep);
                    break;
                case 2:
                    System.out.println("Enter withdraw amount");
                    double wd = sc.nextDouble();
                    sc.nextLine();
                    acc.withdraw(wd);
                    break;
                case 3:
                    acc.displayDetails();
                    break;
                case 4:
                    System.out.print("Enter receiver account number: ");
                    int toAcc = sc.nextInt();
                    sc.nextLine();

                    BankAccount reciever = accounts.get(toAcc);
                    if(reciever != null){
                        System.out.print("Enter amount to transfer: ₹");
                        double amount = sc.nextDouble();
                        sc.nextLine();
                        acc.transfer(reciever, amount);
                    }else{
                        System.out.println("Receiver account not found.");
                    }
                    break;
                case 5:
                    System.out.println("Current Balance: ₹" + acc.getBalance());
                    break;
                case 6:
                    System.out.println("Logged out.");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }while(choice != 6);
    }

    public static void adminLogin(){
        System.out.println("Enter admin username: ");
        String username = sc.nextLine();
        System.out.println("Enter admin password");
        String password = sc.nextLine();

        if (username.equals("admin") && password.equals("sagar@123")) {
            System.out.println("Admin login successful.");
            adminPanel();
        } else {
            System.out.println("Invalid admin credentials.");
        }
    }

    public static void adminPanel() {
        int choice;
        do {
            System.out.println("\n---- Admin Panel ----");
            System.out.println("1. View All Accounts");
            System.out.println("2. Search Account by Number");
            System.out.println("3. Delete an Account");
            System.out.println("4. View Bank Summary");
            System.out.println("5. Logout");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    if (accounts.isEmpty()) {
                        System.out.println("No account found");
                    }else{
                        for(BankAccount acc : accounts.values()){
                            acc.displayDetails();
                        }
                    }
                    break;
                case 2:
                    System.out.print("Enter account number to search: ");
                    int accNum = sc.nextInt(); 
                    sc.nextLine();
                    BankAccount acc = accounts.get(accNum);
                    if (acc != null) {
                        acc.displayDetails();
                    } else {
                        System.out.println("Account not found.");
                    }
                    break;
                case 3:
                    System.out.print("Enter account number to delete: ");
                    int delNum = sc.nextInt();
                    sc.nextLine();
                    if (accounts.remove(delNum) != null) {
                        System.out.println("Account deleted successfully.");
                    } else {
                        System.out.println("Account not found.");
                    }
                    break;
                case 4:
                    double totalBalance = 0;
                    for (BankAccount a : accounts.values()) {
                        totalBalance += a.getBalance();
                    }
                    System.out.println("Total Accounts: " + accounts.size());
                    System.out.println("Total Bank Balance: ₹" + totalBalance);
                    break;
                case 5:
                    System.out.println("Admin logged out.");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        } while (choice != 5);
    }
}
