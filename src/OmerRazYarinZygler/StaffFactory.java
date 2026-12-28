package OmerRazYarinZygler;

//Omer Raz & Yarin Zygler

import java.util.LinkedHashSet;
import java.util.Set;

/**
 * StaffFactory - Implements the Factory Method design pattern.
 * FEATURE ADDED:
 * Centralizes the instantiation of Lecturer, Doctor, and Professor objects based on the normalized degree input.
 * PROBLEM SOLVED:
 * Eliminates the heavy if-else instantiation blocks inside CollegeUI. It delegates the object creation logic to a dedicated class,
 * making the system easier to extend with new staff types.
 */
public class StaffFactory {

    // Utility class - should never be instantiated.
    private StaffFactory() {
    }

    /**
     *
     * @param name           lecturer's full name
     * @param id             lecturer's id number
     * @param degreeName     free-text name of the degree (e.g. "Computer Science")
     * @param degreeLevel    normalized level: "BA", "MA", "DR" or "PROF"
     * @param salary         monthly salary
     * @param departmentName department the lecturer initially belongs to (nullable)
     * @param articleArray   published articles - only meaningful for DOC/PROF, may be empty/null
     * @param institution    institution the professor title was granted from - only meaningful for PROF, may be null
     * @return a Lecturer, Doctor or Professor instance matching degreeLevel
     */
    public static Lecturer createLecturer(String name, int id, String degreeName, String degreeLevel,
                                          int salary, String departmentName,
                                          Set<String> articleArray, String institution) {

        Set<String> articles = (articleArray != null) ? articleArray : new LinkedHashSet<>();

        if ("DOCTOR".equals(degreeLevel)) {
            return new Doctor(name, id, degreeName, degreeLevel, salary, departmentName, articles);
        } else if ("PROFESSOR".equals(degreeLevel)) {
            return new Professor(name, id, degreeName, degreeLevel, salary, departmentName, articles, institution);
        } else {
            return new Lecturer(name, id, degreeName, degreeLevel, salary, departmentName);
        }
    }
}
