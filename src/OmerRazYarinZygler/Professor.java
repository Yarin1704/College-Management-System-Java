package OmerRazYarinZygler;
//Omer Raz & Yarin Zygler
import java.io.Serializable;
import java.util.*;

public class Professor extends Doctor implements NameableObject, Serializable {
    private String institution;

    public Professor(Lecturer other, Set<String> article_array, String institution) {
        super(other, article_array);
        setInstitution(institution);
    }

    public Professor(String Name, int id, String degree, String degreeLevel, int salary, String departmentName, Set<String> article_array, String institution) {
        super(Name, id, degree, degreeLevel, salary, departmentName, article_array);
        setInstitution(institution);
    }

    public String getInstitution() {
        return institution;
    }

    public void setInstitution(String institution) {
        if (institution == null || institution.trim().isEmpty()) {
            this.institution = "Unknown Institution";
        } else {
            this.institution = institution;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Professor professor = (Professor) o;
        return Objects.equals(institution, professor.institution);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), institution);
    }

    @Override
    public String toString() {
        return super.toString() +
                "institution: " + institution + "\n";
    }
}