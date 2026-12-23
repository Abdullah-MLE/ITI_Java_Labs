
public class BankTranscationRecorder{
    public void savedepositeTranscation(double amount){
        try{
        Bank b=new Bank();
        b.deposite(amount);
        
       b.accountAmount+=amount;
        }catch(InvalidAmountException e){
            e.printStackTrace();
        }
    }
}
