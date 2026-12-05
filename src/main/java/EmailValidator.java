public class EmailValidator {

    public boolean isValid(String email) {
        if (email == null || email.isBlank()) {
            return false;
        }
        if (email.contains(" ")) {
            return false;
        }

        int atIndex = email.indexOf('@');
        if (atIndex <= 0 || atIndex == email.length() - 1) {  // @ нет, в начале или в конце
            return false;
        }
        if (email.indexOf('.', atIndex) == -1) {              // нет точки после @
            return false;
        }
        return true;
    }
}