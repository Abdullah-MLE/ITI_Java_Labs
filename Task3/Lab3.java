class Lab3
{
	public static void main(String[] args)
	{
		Person person = new Person();
		person.setName("maria");
		person.setPassword("maria");
		
	}
}

class NotCapitalStart extends RuntimeException
{
	public NotCapitalStart()
	{
		super("Sentence does not start with a capital letter");
	}
}

class PasswordException extends Exception
{
	public PasswordException()
	{
		super("Password is less than 8 characters");
	}
}

class Validations
{
	String checkSentence(String s) throws NotCapitalStart
	{
		if(!Character.isUpperCase(s.charAt(0)))
			throw new NotCapitalStart();
		else
			return s;
	}

	String checkPassword(String s) throws PasswordException
	{
		if(s.length()<8)
			throw new PasswordException();
		else
			return s;
	}

}

class Person
{
	String name;
	String password;
	Validations validation;

	public Person()
	{
		validation = new Validations();
	}
	
	public void setName(String n)
	{
//		name = validation.checkSentence(n);
		try {
			name = validation.checkSentence(n);
		}
		catch(NotCapitalStart e)
		{
			e.printStackTrace();
		}
		finally {
            System.out.println("finally");
        }
	}

	public void setPassword(String p)
	{
		try{
			password = validation.checkPassword(p);
		}
		catch(PasswordException e)
		{
			e.printStackTrace();
		}
		finally {
			System.out.println("finally");
		}
	}
}

