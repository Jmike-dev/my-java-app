// User-defined exception
class AgeNotValidException extends Exception{

    AgeNotValidException(String message){
        super(message);

    }
}

public class ExceptionDemo {

    // Method that throws a user-defined exception
    static void validateAge(int age)
            throws AgeNotValidException
    {
        if (age < 18) {
            throw new AgeNotValidException(
                    "Age must be 18 or above");
        }
        System.out.println("Age is valid");
    }

    public static void main(String[] args)
    {

        // Built-in exception example
        try {
            int result = 10 / 0; // ArithmeticException
        }
        catch (ArithmeticException e){

            System.out.println("Built-in Exception caught: "
                    + e);
        }

        // User-defined exception example
        try {
            validateAge(16);
        }
        catch (AgeNotValidException e) {
            System.out.println(
                    "User-defined Exception caught: "
                            + e.getMessage());
        }
    }
}