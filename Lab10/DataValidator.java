package Lab10;

public class DataValidator {

    // 1. Check if string is non-empty
    public boolean isValid(String input) {
        return input != null && !input.isEmpty();
    }

    // 2. Check if age is valid (18–120)
    public boolean isValid(int age) {
        return age >= 18 && age <= 120;
    }

    // 3. Check if password length is enough
    public boolean isValid(String password, int minLength) {
        return password != null && password.length() >= minLength;
    }
}
