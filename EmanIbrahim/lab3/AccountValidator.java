import java.util.ArrayList;

public class AccountValidator {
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

