 class BignumberRunTimeException extends RuntimeException {

    public BignumberRunTimeException() {
        super("cannot devide by zero ");
    }

    public BignumberRunTimeException(String message) {
        super(message);
    }
}

public class BignumberException extends Exception 
{

public BignumberException ()

				{
					super("this number is very very very big pick one smaller ");
				}

				public BignumberException (String message )

				{
					super(message);
				
				}

			}
				class Main
				{
					public static void main(String[] args) 
					{
					Mathoperation john=new Mathoperation();
					try
					{
						
						System.out.println(john.devide(0));
						System.out.println(	john.qube(2));
						System.out.println(	john.fact(20));
						System.out.println(	john.square(2));
					}

					catch(BignumberException e)
					{
						System.out.println(e.getMessage());

					}

					finally
					{
						System.out.println("Thanks for using our app ");

					}
					} 

				}



	 class Mathoperation
	{
		int fact(int n) throws BignumberException
		{
		if(n>15)throw new BignumberException("number too big for factorial");
		if(n==1)return 1;
		return n*fact(n-1);
}

int square(int n) throws BignumberException
		{
		if(n>15)throw new BignumberException("number too big for square");
		return  n*n;

}		


int qube(int n) throws BignumberException
		{
		if(n>15)throw new BignumberException("number too big for qube");
			return n*n*n;
}	



int devide(int n) throws BignumberException
		{


				if(n==0)
				{

					throw    new BignumberRunTimeException("Cannot devide by zero");        
				}
		return n/n;
    }
}

	


	