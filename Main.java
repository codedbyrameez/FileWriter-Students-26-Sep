import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        Class class1 = new Class();
        Class class2 = new Class();
        Class class3 = new Class();

        class1.setClass1("Class-4");
        class2.setClass2("Class-6");
        class3.setClass3("Class-8");

        String[] names = {"'Rameez1'", "'Rameez2'", "'Rameez3'"};
        String[] classes = {class1.getClass1(), class2.getClass2(), class3.getClass3()};

        try (FileWriter writer = new FileWriter("C:\\Users\\hp\\OneDrive\\Desktop\\New_text.txt")) {
            writer.write("Registered Students:\n");
            for (int i = 0; i < names.length; i++) {
                writer.write(names[i] + " from " + classes[i] + "\n");
            }
        } catch (IOException e) {
            System.out.println("Something went wrong...");
        }
    }
}
