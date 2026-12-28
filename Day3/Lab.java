/*class InsufficientBalanceException extends Exception{
    public InsufficientBalanceException(){
        super("Not enough balance");
    }
}
class BankAccount{
        double balance=12000;
	public void withdraw(double amount) throws InsufficientBalanceException{
		if(amount>balance){
			throw new InsufficientBalanceException();
		}
		balance-=amount;
		System.out.println("Withdrawal successful");
	}
	public void transfer(double amount) throws InsufficientBalanceException{
		if(amount>balance){
			throw new InsufficientBalanceException();
		}
		balance-=amount;
		System.out.println("transfer successfully");
	}
	public void pay(double amount) throws InsufficientBalanceException{
		if(amount>balance){
			throw new InsufficientBalanceException();
		}
		balance-=amount;
		System.out.println("paid successfully");
	}
	
}
*/
class InsufficientBalanceException extends RuntimeException{
    public InsufficientBalanceException(){
        super("Not enough balance");
    }
}
class BankAccount{
        double balance=12000;
	public void withdraw(double amount) {
		if(amount>balance){
			throw new InsufficientBalanceException();
		}
		balance-=amount;
		System.out.println("Withdrawal successful");
	}
	public void transfer(double amount) {
		if(amount>balance){
			throw new InsufficientBalanceException();
		}
		balance-=amount;
		System.out.println("transfer successfully");
	}
	public void pay(double amount) {
		if(amount>balance){
			throw new InsufficientBalanceException();
		}
		balance-=amount;
		System.out.println("paid successfully");
	}
	
}

class Lab{
	
	public static void main(String[] args){
		BankAccount acc=new BankAccount(); 
		try{
			acc.withdraw(100000);
			acc.transfer(188888);
			acc.pay(130000);
			
		}catch(InsufficientBalanceException e){
			 System.out.println(e.getMessage());
		}
	}
	


}
