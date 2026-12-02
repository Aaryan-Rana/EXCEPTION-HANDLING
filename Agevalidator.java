public class Agevalidator {
    static void verifying(int age)
            throws invalidageexception {
        if (age < 18) {
            throw new invalidageexception("Minimum age is 18");
        }
        System.out.println("Eligile");
    }

    public static void main(String[] args) {
        try {
            verifying(16);
        } catch (invalidageexception e) {
            System.out.println(e.getMessage());
        }
    }

}

class invalidageexception extends Exception {
    invalidageexception(String message) {
        super(message);
    }

}
