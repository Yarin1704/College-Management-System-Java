package OmerRazYarinZygler;

//Omer Raz & Yarin Zygler

import java.util.Collection;
import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

/**
 * ReportsFacade - Implements the Facade design pattern.
 * FEATURE ADDED:
 * Provides a single, simplified interface for generating sorted reports and calculating average salaries.
 * PROBLEM SOLVED:
 * Removes complex sorting logic and data formatting from the CollegeUI.
 * This keeps the UI class focused strictly on user interaction and hides the system's inner complexity.
 */
public class ReportsFacade {

    public void printLecturersSortedByName(Collection<Lecturer> lecturers) {
        Set<Lecturer> sorted = new TreeSet<>(Comparator.comparing(Lecturer::getName));
        sorted.addAll(lecturers);
        printLecturers(sorted);
    }

    public void printLecturersSortedBySalary(Collection<Lecturer> lecturers) {
        Set<Lecturer> sorted = new TreeSet<>(
                Comparator.comparingInt(Lecturer::getSalary).thenComparing(Lecturer::getName));
        sorted.addAll(lecturers);
        printLecturers(sorted);
    }

    public void printCommitteesSortedByName(Collection<Committee> committees) {
        Set<Committee> sorted = new TreeSet<>(Comparator.comparing(Committee::getName));
        sorted.addAll(committees);
        printCommittees(sorted);
    }

    public void printCommitteesSortedBySize(Collection<Committee> committees) {
        Set<Committee> sorted = new TreeSet<>(
                Comparator.<Committee>comparingInt(c -> c.getArrayOfLecturers().size())
                        .thenComparing(Committee::getName));
        sorted.addAll(committees);
        printCommittees(sorted);
    }

    public void printAverageSalary(Management_Class manager, Collection<Lecturer> lecturers, String groupLabel) {
        double avg = manager.calcSalaryAVG(lecturers);
        System.out.println("The average salary of " + groupLabel + " is: " + avg);
    }

    private void printLecturers(Set<Lecturer> lecturers) {
        System.out.println("\nAll Lecturers Info:");
        for (Lecturer lecturer : lecturers) {
            System.out.println(lecturer.toString());
        }
    }

    private void printCommittees(Set<Committee> committees) {
        System.out.println("\nAll Committees Info:");
        for (Committee committee : committees) {
            System.out.println(committee.toString());
        }
    }
}
