import java.io.*;

// custom exception class - must extend Exception (or RuntimeException)
class InvalidItemException extends Exception {
    public InvalidItemException(String message) {
        super(message); // pass message to parent Exception class
    }
}

public class Shipment {

    // this is how you define data type of array
    static String[] carNames = {"toyota", "vox Wagon", "BMW"};

    // this is creating a class attribute
    String laptop;

    // creating a constructor must match the class name
    public Shipment() {
        // NB strings in java must be double quotes not single
        laptop = "hp";
    }

    // this is how you create a method AKA functions in java
    boolean itemIsCar(String item) {
        for (String car : carNames) {
            if (item.equals(car)) {
                return true;  // name matches a car
            }
        }
        return false; // no match found
    }

    // writes the carNames array to a file using FileOutputStream + BufferedWriter
    void writeItemsToFile(String fileName) {
        BufferedWriter writer = null;
        try {
            FileOutputStream fos = new FileOutputStream(fileName);
            writer = new BufferedWriter(new OutputStreamWriter(fos));

            for (String car : carNames) {
                writer.write(car);
                writer.newLine(); // moves to next line after each car
            }
            System.out.println("Items written to file successfully.");

        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        } finally {
            // finally always runs - good place to close resources
            try {
                if (writer != null) writer.close();
            } catch (IOException e) {
                System.out.println("Error closing writer: " + e.getMessage());
            }
        }
    }

    // reads items back from the file using FileInputStream + BufferedReader
    void readItemsFromFile(String fileName) {
        BufferedReader reader = null;
        try {
            FileInputStream fis = new FileInputStream(fileName);
            reader = new BufferedReader(new InputStreamReader(fis));

            String line;
            while ((line = reader.readLine()) != null) {
                // throw our custom exception if the line isn't a valid car
                if (!itemIsCar(line)) {
                    throw new InvalidItemException(line + " is not a valid car name");
                }
                System.out.println("Valid car found: " + line);
            }

        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        } catch (InvalidItemException e) {
            // this catches OUR custom exception specifically
            System.out.println("Custom exception caught: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        } finally {
            try {
                if (reader != null) reader.close();
            } catch (IOException e) {
                System.out.println("Error closing reader: " + e.getMessage());
            }
            System.out.println("Finally block executed - read operation complete.");
        }
    }

    static void main() {
        // you create an object to print it within its class
        Shipment mylaptopConstructor = new Shipment();
        System.out.println(mylaptopConstructor.laptop);

        // demo the new file methods
        mylaptopConstructor.writeItemsToFile("cars.txt");
        mylaptopConstructor.readItemsFromFile("cars.txt");
    }
}