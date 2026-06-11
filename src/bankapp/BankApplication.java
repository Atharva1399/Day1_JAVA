package bankapp;
import java.util.Scanner;
public class BankApplication{
	public static void main(String[]args ) {
		System.out.println("1.create Account");
		System.out.println("2.show details");
		System.out.println("3.Edit details");
		System.out.println("4.withdraw");
		System.out.println("5.Deposite");
		System.out.println("6.check balence");
		System.out.println("7.Delete Account");
		System.out.println("8.exit");
		
		int ch;
		Scanner sc = new Scanner(System.in);
		int day = 0, month = 0, year = 0;
		String name =" ", city = " ", email = " ";
		double balance = 0;
		long cellNo = 0;
		do {
		System.out.println("enter your choice");
		ch = sc.nextInt();
		switch(ch) {
		case 1:
		System.out.println("enter your name city email cellNo balance");
		name = sc .next();
		city= sc .next();
	    email= sc .next();  
	    cellNo= sc .nextLong();
	    balance= sc .nextDouble();
	    System.out.println("Enter new DOB in format of day month year");
	    day= sc .nextInt();
	    month= sc .nextInt();
	    year= sc .nextInt();
	        break;
	    case 4:
	    System.out.println("Enter amount to withdraw");
	    double amount = sc.nextDouble();
	    if (amount > balance) {
	        System.out.println("Insufficient balance");
	    } else {
	        balance -= amount;
	        System.out.println("Withdrawal successful. Remaining balance: " + balance);
	    }
	    break;
	    case 5:
	        System.out.println("Enter amount to deposit");
	    double amount1 = sc.nextDouble();
	    balance += amount1;
	    System.out.println("Deposit successful. Updated balance: " + balance);
	    break;
	    case 6:
	        System.out.println("Your balance is " + balance);
	    break;
	    case 7:
	        System.out.println("Are you sure you want to delete your account? (yes/no)");
	        boolean confirm = sc.nextBoolean();
	        if (confirm) {
	            name = " ";
	            city = " ";
	            email = " ";
	            cellNo = 0;
	            balance = 0;
	            day = 0;
	            month = 0;
	            year = 0;
	            System.out.println("Account deleted successfully.");
	        } else {
	            System.out.println("Account deletion cancelled.");
	        }
	    break;
	    case 8:
	        
	    break;
	  
	}
	}while(ch!=8);     
	}
	}
		