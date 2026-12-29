import java.util.ArrayList;

public class lab3 {
	public static void main(String[] args) {

		ArrayList<String> userNames = new ArrayList<>();
		ArrayList<String> userEmails = new ArrayList<>();

		AccountValidator account = new AccountValidator();
		try {
			account.validateUsername("user", userNames);
			System.out.println(userNames.get(0));
			account.validateUsername("user", userNames);
		}
		catch (InvalidFormatException | RegistrationConflictException e) {
			System.out.println(e.getMessage());
		}
		finally {
			System.out.println("Finally: 1");
		}

		try {
			account.validateEmail("email@gmail.com", userEmails);
			System.out.println(userEmails.get(0));
			account.validateEmail("emailgmailcom", userEmails);
		}
		catch (InvalidFormatException | RegistrationConflictException e) {
			System.out.println(e.getMessage());
		}
		finally {
			System.out.println("Finally: 2");
		}

		try {
			account.validatePassword("pas");
		}
		catch (InvalidFormatException E) {
			System.out.println(E.getMessage());
		}
		finally {
			System.out.println("Finally: 3");
		}
	}
}

