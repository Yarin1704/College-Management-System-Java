package OmerRazYarinZygler;

//Omer Raz & Yarin Zygler

import java.io.Serializable;
import java.util.*;

public class Committee implements NameableObject, Comparable<Committee>, Cloneable, Serializable {
    private String name;
    private Set<Lecturer> arrayOfLecturers;
    private Degree degreeLevel;
    private Lecturer chairMan;

    public Committee(String name, Set<Lecturer> arrayOfLecturers, String degreeLevel, Lecturer ChairMan) {
        setName(name);
        setArrayOfLecturers(arrayOfLecturers);
        setDegreeLevel(degreeLevel);
        setChairMan(ChairMan);
    }

    public Committee(Committee committee){
        setName(committee.name);
        setChairMan(committee.chairMan);
        setDegreeLevel(committee.degreeLevel.getDegree());
        setArrayOfLecturers(committee.arrayOfLecturers);
    }

    public Degree getDegreeLevel() {
        return degreeLevel;
    }

    public void setDegreeLevel(String level) {
        try {
            this.degreeLevel = Degree.valueOf(level.toUpperCase());
        } catch (IllegalArgumentException | NullPointerException e) {
            System.err.println("Invalid degree level provided.");
        }
    }

    public String getName() {
        return name;
    }

    public Lecturer getChairMan() {
        return chairMan;
    }

    public Set<Lecturer> getArrayOfLecturers() {
        return arrayOfLecturers;
    }

    public void setName(String nameOfCommittee) {
        this.name = nameOfCommittee;
    }

    public void setChairMan(Lecturer ChairMan) {
        this.chairMan = ChairMan;
    }

    @Override
    public int compareTo(Committee o) {
        return this.arrayOfLecturers.size() - o.getArrayOfLecturers().size();
    }

    public String getCompareToResult(int result, String nameOfComparedCommittee){
        if (result < 0)
            return "'" + nameOfComparedCommittee + "' has more lecturers than '" + name +"'!\n";
        else if (result > 0)
            return "'" + name + "' has more lecturers than '" + nameOfComparedCommittee +"'!\n";
        else
            return "They both have the same amount of lecturers!\n";
    }

    @Override
    protected Committee clone() throws CloneNotSupportedException {
        Committee clone = (Committee) super.clone();
        clone.setArrayOfLecturers(new HashSet<>(this.arrayOfLecturers));
        clone.setName(clone.getName() + "-new");
        return clone;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Committee committee = (Committee) o;
        return Objects.equals(name, committee.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }

    @Override
    public String toString() {
        return "name of committee: " + name + "\n" +
                "Committee's lecturers: " + formatListOfLecturers(arrayOfLecturers) + "\n" +
                "Committee required degree: " + degreeLevel + "\n" +
                "Chair man: " + chairMan.getName() + "\n";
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

    public void setArrayOfLecturers(Set<Lecturer> arrayOfLecturers) {
        if (arrayOfLecturers != null) {
            this.arrayOfLecturers = new HashSet<>(arrayOfLecturers);
        } else {
            this.arrayOfLecturers = new HashSet<>();
        }
    }
}