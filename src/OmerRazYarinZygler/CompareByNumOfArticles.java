package OmerRazYarinZygler;
//Omer Raz & Yarin Zygler
import java.util.Comparator;

public class CompareByNumOfArticles implements Comparator<Committee> {
    @Override
    public int compare(Committee o1, Committee o2) {
        return countArticles(o1) - countArticles(o2);
    }

    private int countArticles(Committee committee) {
        int sum = 0;
        for (Lecturer lecturer : committee.getArrayOfLecturers()) {
            if (lecturer instanceof Doctor dr) {
                sum += dr.getArticleArray().size();
            }
        }
        return sum;
    }

    public String getCompareResultMessage(int result, Committee o1, Committee o2){
        if (result < 0)
            return "'" + o2.getName() + "' has more articles than '" + o1.getName() + "'!\n";
        else if (result > 0)
            return "'" + o1.getName() + "' has more articles than '" + o2.getName() + "'!\n";
        else
            return "They both have the same amount of articles!\n";
    }
}