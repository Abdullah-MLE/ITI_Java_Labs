public class Bank{ //ch
    double accountAmount=0;
    void withdraw(double amount)throws InvalidAmountException{
   
       accountAmount-=amount;
       if(accountAmount<0){
        throw new InvalidAmountException();
       }
     
    }

    void deposite(double amount)throws InvalidAmountException{
  
      
       if(amount<0){
        throw new InvalidAmountException();
       }
        accountAmount+=amount;
     
    }

      double transfer(double senderAmount, double recieverAmount,double amount)throws InvalidAmountException{
     
      
       if(senderAmount<amount){
        throw new InvalidAmountException();
       }
        senderAmount-=amount;
        recieverAmount+=amount;
    
      return senderAmount-amount;
    }


    public static void  main(String args[]){
       Bank b=new Bank();

    try{
        b.withdraw(20);
        b.deposite(-300);
        b.transfer(800, 1000, 2000);
    }catch(InvalidAmountException e){
         e.printStackTrace();
    }

    BankTranscationRecorder bt=new BankTranscationRecorder();
    bt.savedepositeTranscation(-200.0);
    }
}