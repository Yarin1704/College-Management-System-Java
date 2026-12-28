package OmerRazYarinZygler;
//Omer Raz & Yarin Zygler
import java.io.Serializable;
import java.util.*;

public class Department implements NameableObject, Serializable {
    private String name;
    private int numOfStudent;
    private Set<Lecturer> arrayOfLecturers;

    public Department(String name, Set<Lecturer> arrayOfLecturers, int numOfStudent) {
        setName(name);
        setNumOfStudent(numOfStudent);
        setArrayOfLecturers(arrayOfLecturers);
    }

    public Department(Department department){
        setName(department.name);
        setNumOfStudent(department.numOfStudent);
        setArrayOfLecturers(department.arrayOfLecturers);
    }

    public Set<Lecturer> getArrayOfLecturers() {
        return arrayOfLecturers;
    }

    public int getNumOfStudent() {
        return numOfStudent;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(name == null){
            this.name = "Unknown";
        }
        else
            this.name = name;
    }

    public void setNumOfStudent(int numOfStudent) {
        if (numOfStudent < 0)
            this.numOfStudent = 0;
        else
            this.numOfStudent = numOfStudent;
    }

    public void setArrayOfLecturers(Set<Lecturer> lecturers) {
        if (lecturers != null) {
            this.arrayOfLecturers = new HashSet<>(lecturers);
        } else {
            this.arrayOfLecturers = new HashSet<>();
        }
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Department that = (Department) o;
        return Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }

    @Override
    public String toString() {
        return "Department:" + '\n' +
                "name:'" + name + '\n' +
                "numOfStudent:" + numOfStudent + '\n' +
                "arrayOfLecturers:" + formatListOfLecturers(arrayOfLecturers);
    }

    private String formatListOfLecturers(Set<Lecturer> set){
        if (set == null || set.isEmpty()) {
            return "None";
        }
        StringBuilder result = new StringBuilder();
        Iterator<Lecturer> it = set.iterator();
        boolean first = true;
        while(it.hasNext()){
            if(!first) {
                result.append(", ");
            }
            result.append(it.next().getName());
            first = false;
        }
        return result.toString();
    }
}