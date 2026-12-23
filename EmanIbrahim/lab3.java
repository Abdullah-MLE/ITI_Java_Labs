import java.util.ArrayList;

class RegistrationConflictException extends Exception {
	public RegistrationConflictException(String message) {
		super(message);
	}
}

class InvalidFormatException extends RuntimeException {
	public InvalidFormatException(String message) {
		super(message);
	}
}

class AccountValidator {
	AccountValidator() {}

	public void validateUsername(String username, ArrayList<String> existingUsers) throws RegistrationConflictException {
		if (username == null || username.isBlank()) {
			throw new InvalidFormatException("username cannot be empty");
		}
		for (String user : existingUsers) {
			if (username.trim().equals(user)) {
				throw new RegistrationConflictException("Username Exist.");
			}
		}
		existingUsers.add(username.trim());
	}

	public void validateEmail(String userEmail, ArrayList<String> existingEmail) throws RegistrationConflictException {
		if (userEmail == null || userEmail.isBlank() || !userEmail.contains("@") || !userEmail.contains(".")) {
			throw new InvalidFormatException("Invalid Email");
		}
		for (String email : existingEmail) {
			if (userEmail.equals(email)) {
				throw new RegistrationConflictException("Email Exist.");
			}
		}
		existingEmail.add(userEmail);
	}

	public void validatePassword(String userPassword) {
		if (userPassword == null || userPassword.length() < 4) {
			throw new InvalidFormatException("Password cannot be less than 4 characters");
		}
	}
}

class lab3 {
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