package OmerRazYarinZygler;
//Omer Raz & Yarin Zygler
import OmerRazYarinZygler.Exceptions.*;
import java.io.Serializable;
import java.util.*;

public class Management_Class implements Serializable {
    private static final long serialVersionUID = 1L;

    private String college;
    private final Map<String, Lecturer> lecturersData;
    private final Map<String, Committee> committeesData;
    private final Map<String, Department> departmentData;

    public Management_Class(String college, Map<String, Lecturer> lecturersData, Map<String, Committee> committeesData, Map<String, Department> departmentArray) {
        this.college = college;
        this.lecturersData = new HashMap<>(lecturersData);
        this.committeesData = new HashMap<>(committeesData);
        this.departmentData = new HashMap<>(departmentArray);
    }

    public Map<String, Lecturer> getLecturersData() {
        return lecturersData;
    }

    public Map<String, Committee> getCommitteesData() {
        return committeesData;
    }

    public Map<String, Department> getDepartmentData() {
        return departmentData;
    }

    public String getCollege() {
        return college;
    }

    public void setCollege(String college) {
        this.college = college;
    }

    public <T> T getObjectByName(String name, Map<String, T> map, String typeName) throws ValueNotExistException {
        T obj = map.get(name);
        if (obj == null) {
            throw new ValueNotExistException(typeName + " '" + name + "' doesn't exist!");
        }
        return obj;
    }

    public void isPositive(int num) throws NegativeNumberException{
        if(num < 0)
            throw new NegativeNumberException("Your Input is negative! type properly!");
    }

    public void isNameInArray(String name, Map<String, ?> map) throws AlreadyInArrayException {
        if (map.containsKey(name)) {
            throw new AlreadyInArrayException("The name '" + name + "' already exists!");
        }
    }

    public <T extends NameableObject> void isNameInArray(String name, Collection<T> list) throws AlreadyInArrayException {
        for (T item : list) {
            if (item.getName().equals(name)) {
                throw new AlreadyInArrayException("The name '" + name + "' already exists in this list!");
            }
        }
    }

    public void isNameEqualChairMan(String name1,String name2) throws EqualException{
        if(name1.equals(name2))
            throw new EqualException("The lecturer is the Chair Man of this committee!");
    }

    public void isEqualThrowException(String name1,String name2, String msg) throws EqualException{
        if(name1.equals(name2))
            throw new EqualException("Please compare between different " + msg +"!");
    }

    public String isLevelOfDegreeExist(String level) throws DegreeLevelNotExistException {
        for (Degree d : Degree.values()) {
            if (d.getDegree().equalsIgnoreCase(level)) {
                return d.name();
            }
        }
        throw new DegreeLevelNotExistException("Type again, '" + level + "' is not a proper degree! Use only: BA, MA, DR, PROF");
    }

    public double calcSalaryAVG(Collection<Lecturer> list) {
        double sum = 0;
        if (list == null || list.isEmpty()) {
            return 0.0;
        }
        for (Lecturer lecturer : list) {
            sum += lecturer.getSalary();
        }
        return sum / list.size();
    }

    public void checkIfDegreeLevelMatched(Committee committee,Lecturer lecturer) throws DegreeUnmatchedException{
        Degree requiredDegree = committee.getDegreeLevel();
        if (!requiredDegree.equals(lecturer.getLevelOfDegrees())){
            throw new DegreeUnmatchedException(lecturer.getName() + " doesn't has the required degree in order to be in " + committee.getName() + " he has to be a " + committee.getDegreeLevel().getDegree());
        }
    }
}