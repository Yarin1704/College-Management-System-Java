package OmerRazYarinZygler;
//Omer Raz & Yarin Zygler
import java.io.Serializable;
import java.util.*;

public class Doctor extends Lecturer implements Comparable<Doctor>, NameableObject, Serializable {
    protected Set<String> articleArray;

    public Doctor(Lecturer other, Set<String> articleArray) {
        super(other);
        setArticleArray(articleArray);
    }

    public Doctor(String Name, int id, String degree, String degreeLevel, int salary, String departmentName, Set<String> article_array) {
        super(Name, id, degree, degreeLevel, salary, departmentName);
        setArticleArray(article_array);
    }

    public Set<String> getArticleArray() {
        return articleArray;
    }

    public void setArticleArray(Set<String> articleArray) {
        if (articleArray != null) {
            this.articleArray = new HashSet<>(articleArray);
        } else {
            this.articleArray = new HashSet<>();
        }
    }

    public int getNumOfArticles(){
        return articleArray.size();
    }

    @Override
    public int compareTo(Doctor o) {
        return this.articleArray.size() - o.articleArray.size();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Doctor doctor = (Doctor) o;
        return Objects.equals(articleArray, doctor.articleArray);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), articleArray);
    }

    @Override
    public String toString() {
        return super.toString() +
                "Articles: " + formatArticleList(articleArray) + "\n";
    }

    private String formatArticleList(Set<String> set){
        if (set == null || set.isEmpty()) {
            return "None";
        }
        StringBuilder result = new StringBuilder();
        Iterator<String> it = set.iterator();
        boolean first = true;

        while(it.hasNext()){
            if(!first) {
                result.append(", ");
            }
            result.append(it.next());
            first = false;
        }
        return result.toString();
    }
}