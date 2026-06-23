//In order to run a file in java a file must have a class with the same name and must be start capital
public class Shipment {

    // this is how you define data type of array
    static String[] carNames = {"toyota", "vox Wagon", "BMW"};

    //      this is creating a class attribute
    String laptop;

    //      creating a constractor must match the class name
    public Shipment() {
//          NB classes in java must be double quotes not single
        laptop = "hp";
    }

    //      this is how you create a method AKA functions in java
    boolean itemIsCar(String item) {
        for (String car : carNames) {
            if (item.equals(car)) {
                return true;  // name matches a car
            }
        }
        return false; // no match found
    }

    static void main() {
//          you create an object to print it with in its class
        Shipment mylaptopConstructor = new Shipment();
        System.out.println(mylaptopConstructor.laptop);
    }
}