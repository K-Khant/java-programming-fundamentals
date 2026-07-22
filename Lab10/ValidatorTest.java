package Lab10;

public class ValidatorTest {
    public static void main(String[] args) {
        DataValidator validator = new DataValidator();

        // Test string validation
        System.out.println("String 'Hello': " + validator.isValid("Hello"));
        System.out.println("Empty string: " + validator.isValid(""));
        System.out.println("Null string: " + validator.isValid((String) null));

        // Test age validation
        System.out.println("Age 25: " + validator.isValid(25));
        System.out.println("Age 17: " + validator.isValid(17));
        System.out.println("Age 121: " + validator.isValid(121));

        // Test password validation
        System.out.println("Password 'secret', min 6: " + validator.isValid("secret", 6));
        System.out.println("Password 'abc', min 6: " + validator.isValid("abc", 6));
        System.out.println("Password null, min 6: " + validator.isValid(null, 6));
    }
}
