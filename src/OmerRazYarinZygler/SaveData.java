package OmerRazYarinZygler;
//Omer Raz & Yarin Zygler
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.util.*;

public class SaveData {
    public static void save(Set<Management_Class> managementClass) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("college_data.ser"))) {
            out.writeObject(managementClass);
            System.out.println("Data is saved!");
        } catch (IOException e) {
            System.err.println("Error in saving data: " + e.getMessage());
        }
    }
}