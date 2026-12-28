package OmerRazYarinZygler;

import java.util.*;

//Omer Raz & Yarin Zygler
public class Main {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Set<Management_Class> allColleges;
        allColleges = LoadData.load();

        if (allColleges == null)
            allColleges = new HashSet<>();

        System.out.println("Please enter the name of the college you want to manage: ");
        String desiredCollegeName = scan.nextLine();
        Management_Class currentCollege = null;

        for (Management_Class college : allColleges) {
            if (college.getCollege().equalsIgnoreCase(desiredCollegeName)) {
                currentCollege = college;
                break;
            }
        }

        if (currentCollege == null) {
            currentCollege = new Management_Class(desiredCollegeName, new HashMap<>(), new HashMap<>(), new HashMap<>());
            allColleges.add(currentCollege);
            System.out.println("College '" + desiredCollegeName + "' created and selected.");
        } else {
            System.out.println("Managing data for existing college: " + currentCollege.getCollege());
        }

        CollegeUI ui = new CollegeUI(currentCollege);
        ui.loopMenu();

        SaveData.save(allColleges);
        scan.close();
    }
}