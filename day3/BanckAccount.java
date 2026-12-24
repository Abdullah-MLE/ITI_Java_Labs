public class BanckAccount {
    private double amount = 9000;
    public void withdraw(double x) throws WithdrawAndDepositExeption{
            if(x > 5000.0){
                throw new WithdrawAndDepositExeption("Can not withdraw more than 5000 EGP");
            }
            if(x <= 0.0){
                throw new WithdrawAndDepositExeption("value invalid");
            }

            amount-=x;
            System.out.println("the amount after withdraw is: "+ amount);
    }
    public void deposit (double x) throws  WithdrawAndDepositExeption{
        if(x<=0.0){
            throw new WithdrawAndDepositExeption(" Value is invalid");
        }
        if(x > 5000.0){
            throw new WithdrawAndDepositExeption("Value must be less than or equal 5000 EGP");
        }
        amount+=x;
        System.out.println("the amount after deposit is: "+ amount);

    }

}
