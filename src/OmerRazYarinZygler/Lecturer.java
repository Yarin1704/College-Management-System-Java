package OmerRazYarinZygler;
//Omer Raz & Yarin Zygler
import java.io.Serializable;
import java.util.*;

public class Lecturer implements NameableObject, Serializable {
    protected String name;
    protected int id;
    protected String degreeName;
    protected Degree degreeLevel;
    protected int salary;
    protected String departmentName;
    protected Set<Committee> friendInCommittees;

    public Lecturer(String name, int id, String degree, String degreeLevel, int salary, String departmentName){
        setName(name);
        setId(id);
        setDegreeName(degree);
        setDegreeLevel(degreeLevel);
        setSalary(salary);
        setDepartment(departmentName);
        this.friendInCommittees = new HashSet<>();
    }

    public Lecturer(Lecturer other){
        setName(other.name);
        setSalary(other.salary);
        setDegreeName(other.degreeName);
        setDegreeLevel(other.getLevelOfDegrees().name());
        setId(other.id);
        this.friendInCommittees = new HashSet<>(other.friendInCommittees);
    }

    public Lecturer(String name,int id,String degree,String degreeLevel,int salary, String departmentName, Set<String> articlesSet){
        this(name, id, degree, degreeLevel, salary, departmentName);
    }

    @Override
    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public String getDegreeName() {
        return degreeName;
    }

    public Degree getLevelOfDegrees() {
        return degreeLevel;
    }

    public int getSalary() {
        return salary;
    }

    public String getDepartment() {
        return departmentName;
    }

    public Set<Committee> getFriendInCommittees() {
        return friendInCommittees;
    }

    public void setDepartment(String departmentName) {
        if (departmentName == null)
            this.departmentName = "Unknown";
        else
            this.departmentName = departmentName;
    }

    @Override
    public void setName(String fullName) {
        if(fullName == null)
            this.name = "UnKnown";
        else
            this.name = fullName;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setFriendInCommittees(Set<Committee> friendInCommittees) {
        if (friendInCommittees != null) {
            this.friendInCommittees = new HashSet<>(friendInCommittees);
        } else {
            this.friendInCommittees = new HashSet<>();
        }
    }

    public void setDegreeName(String degree) {
        if(degree == null)
            this.degreeName = "Unknown";
        else
            this.degreeName = degree;
    }

    public void setDegreeLevel(String level) {
        try {
            this.degreeLevel = Degree.valueOf(level.toUpperCase());
        } catch (IllegalArgumentException | NullPointerException e) {
            System.err.println("Invalid degree level provided.");
        }
    }

    public void setSalary(int salary) {
        if(salary < 0)
            this.salary = 0;
        else
            this.salary = salary;
    }

    @Override
    public String toString() {
        return "Name: " + name + "\n" +
                "ID: " + id + "\n" +
                "Degree Name: " + degreeName + "\n" +
                "Degree level: " + degreeLevel + "\n" +
                "Salary: " + salary + "\n" +
                "Department name: " + departmentName + "\n" +
                "All the committees they're in: " + formatListOfCommittees(friendInCommittees) + "\n";
    }

    private String formatListOfCommittees(Set<Committee> set){
        if (set == null || set.isEmpty()) {
            return "None";
        }
        StringBuilder result = new StringBuilder();
        Iterator<Committee> it = set.iterator();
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

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Lecturer lecturer = (Lecturer) o;
        return Objects.equals(name, lecturer.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}