public class BankTranscationRuntime {//unchecked
  
    double accountAmount=0;
    void withdraw(double amount)throws InvalidAmountRuntime{
   
       accountAmount-=amount;
       if(accountAmount<0){
        throw new InvalidAmountRuntime();
       }
     
    }

    void deposite(double amount)throws InvalidAmountRuntime{
  
      
       if(amount<0){
        throw new InvalidAmountRuntime();
       }
        accountAmount+=amount;
     
    }

      double transfer(double senderAmount, double recieverAmount,double amount)throws InvalidAmountRuntime{
     
      
       if(senderAmount<amount){
        throw new InvalidAmountRuntime();
       }
        senderAmount-=amount;
        recieverAmount+=amount;
    
      return senderAmount-amount;
    }


    public static void  main(String args[]){
       BankTranscationRuntime b=new BankTranscationRuntime();
//  try{
        b.withdraw(20);
        b.deposite(-300);
        b.transfer(800, 1000, 2000);
    // }catch(InvalidAmountException e){
        //  e.printStackTrace();
    // }
    BankTranscationRecorder bt=new BankTranscationRecorder();
    bt.savedepositeTranscation(-200.0);
    }

}
