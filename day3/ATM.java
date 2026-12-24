public class ATM {
    public void myMethod() {
        try {
            BanckAccount c1 = new BanckAccount();
            c1.withdraw(1000.00);
            c1.withdraw(5000.0);
            c1.deposit(50);
            c1.deposit(-900.0);
            c1.deposit(4000.0);

        }catch (WithdrawAndDepositExeption e){
            System.out.println(e.getMessage());
        }finally {
            System.out.println("finally");
        }



    }
}
