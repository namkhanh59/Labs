package NgoTranNamKhanh;



public class AccountService {

    public boolean registerAccount(String username, String password, String email) {
        if (username == null || username.length() < 3) {
            return false;
        }

        if (!isValidPassword(password)) {
            return false;
        }

        if (!isValidEmail(email)) {
            return false;
        }

        return true;
    }

    private boolean isValidPassword(String password) {
        if (password == null || password.length() <= 6) {
            return false;
        }

        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasSpecial = false;

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) {
                hasUpper = true;
            } else if (Character.isLowerCase(c)) {
                hasLower = true;
            } else if (!Character.isLetterOrDigit(c)) {
                hasSpecial = true;
            }
        }

        return hasUpper && hasLower && hasSpecial;
    }

    public boolean isValidEmail(String email) {
        if (email == null) {
            return false;
        }

        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        return email.matches(emailRegex);
    }
}


