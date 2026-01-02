import java.util.Scanner;

public class User_exception {
	
	int amount=6000;
	int withdraw;
	
	public void m1() {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Withdraw amount:");
		withdraw=sc.nextInt();
		
		if(amount<withdraw) {
			
			throw new Bank("Insufficient Balance..");
			
		}
		else {
			System.out.println("Successfull...");
		}
		
	}
	
	public static void main(String[] args) {
		
	}
}
