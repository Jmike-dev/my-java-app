import java.util.Arrays;

public class Random {
    static String name = "mike";
    static Integer tracom = 26;
    static Float cephus = 26.50f;
    static String[] employees = {"cephus", "mike", "james"};

    static String helloJava() {
        return "hello, java";
    }

    public void checkAge(Integer age) {
        if (age > 26) {
            System.out.println("Age " + age + " is greater than 26");
        } else if (age == 26) {
            System.out.println("Age " + age + "is exactly 26");
        } else {
            System.out.println("Age" + age + "is less than 26");
        }
    }

    static void checkAgeSwitch(Integer age) {
        switch (age > 26 ? "greater" : age == 26 ? "equal" : "less") {
            case "greater":
                System.out.println("Age " + age + " is greater than 26");
                break;
            case "equal":
                System.out.println("Age " + age + " is exactly 26");
                break;
            case "less":
                System.out.println("Age " + age + " is less than 26");
                break;
            default:
                System.out.println("Unknown age");
        }
    }
}
//
//    public static void main(String[] args) {
//        System.out.println(checkAge(100)); // ✅ prints: Hello, World!
//    }
//
//    public static void main(String[] args) {
//        checkAge(100);
//        checkAgeSwitch(200);
//    }

//}
