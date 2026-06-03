
public class BankAccount {

	public
	int balance = 10000;
	public void deposit()
	{
	int depositAmount = 2000;
	int updatedbalance =balance + depositAmount;
	System.out.print("Current Balance: " + balance + "\n" + "Deposit Amount: " + depositAmount + "\n" + "Updated Balance: " + updatedbalance);
	}
	public static void main(String[] args) {
	BankAccount user =new BankAccount();
	user.deposit();
	}

}
