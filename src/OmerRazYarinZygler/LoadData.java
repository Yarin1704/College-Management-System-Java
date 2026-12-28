package OmerRazYarinZygler;
//Omer Raz & Yarin Zygler
import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.util.*;

public class LoadData {
    public static Set<Management_Class> load() {
        File file = new File("college_data.ser");
        if (!file.exists()) {
            System.out.println("No saves were found! starting new!");
            return null;
        }

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            Set<Management_Class> ManagementClass = (Set<Management_Class>) in.readObject();
            System.out.println("Data loaded!");
            return ManagementClass;
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Failed loading data: " + e.getMessage());
            return null;
        }
    }
}