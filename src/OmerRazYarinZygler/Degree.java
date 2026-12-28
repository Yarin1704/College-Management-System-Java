package OmerRazYarinZygler;
//Omer Raz & Yarin Zygler
import OmerRazYarinZygler.Exceptions.LowDegreeLevelException;

public enum Degree {
    BACHELOR("BA", 1),
    MASTER("MA", 2),
    DOCTOR("DR", 3),
    PROFESSOR("PROF", 4);

    private final String degree;
    private final int rank;

    Degree(String degree, int rank) {
        this.degree = degree;
        this.rank = rank;
    }

    public String getDegree() {
        return degree;
    }

    public boolean isDrOrAbove() {
        return this.rank >= DOCTOR.rank;
    }

    public void validateDrOrAbove() throws LowDegreeLevelException {
        if (!isDrOrAbove()) {
            throw new LowDegreeLevelException("The lecturer must be Doctor or Professor!");
        }
    }
}