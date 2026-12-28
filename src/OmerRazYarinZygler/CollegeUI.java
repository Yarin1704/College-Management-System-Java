package OmerRazYarinZygler;

//Omer Raz & Yarin Zygler

import OmerRazYarinZygler.Exceptions.*;
import java.util.*;

public class CollegeUI {

    static final Scanner scan = new Scanner(System.in);
    private Management_Class manager;

    // Facade instance used for all sorting/statistics reports (see ReportsFacade for pattern explanation).
    private final ReportsFacade reportsFacade = new ReportsFacade();

    public CollegeUI(Management_Class manager) {
        this.manager = manager;
    }

    public void loopMenu() {
        boolean showMenu = true;
        while(showMenu){
            menuPanel();
            int op = getIntFromUser("Please enter the wanted operation: ");
            scan.nextLine();
            switch (op) {
                case 0:
                    System.out.println("Good bye!");
                    showMenu = false;
                    break;
                case 1:
                    try{
                        String lecturerName = getStrFromUser("Please enter new lecturer name: ");
                        if (manager.getLecturersData().containsKey(lecturerName)) {
                            throw new AlreadyInArrayException("The name '" + lecturerName + "' already exists!");
                        }
                        int newLecturerId = getIntFromUser("Please enter the id:");
                        scan.nextLine();
                        manager.isPositive(newLecturerId);
                        String newLecturerDegree = getStrFromUser("Please enter the name of degree:");

                        String userInputDegree = getStrFromUser("Please enter the degree(BA, MA, DR, PROF):");
                        String newLecturerLevelOfDegrees = userInputDegree.toUpperCase();

                        newLecturerLevelOfDegrees = manager.isLevelOfDegreeExist(newLecturerLevelOfDegrees);
                        int newLecturerSalary = getIntFromUser("Please enter the salary:");
                        scan.nextLine();
                        manager.isPositive(newLecturerSalary);

                        Set<String> articlesList = new LinkedHashSet<>();
                        String institution = null;

                        if (newLecturerLevelOfDegrees.equals("DOCTOR") || newLecturerLevelOfDegrees.equals("PROFESSOR")) {
                            int num_of_articles = getIntFromUser("How many articles have you wrote?");
                            scan.nextLine();
                            manager.isPositive(num_of_articles);
                            for (int i = 0; i < num_of_articles; i++) {
                                String articleName = getStrFromUser("Please enter an article name: ");
                                articlesList.add(articleName);
                            }
                            if (newLecturerLevelOfDegrees.equals("PROFESSOR")) {
                                institution = getStrFromUser("Please enter the institution you've got your professor title from: ");
                            }
                        }

                        // Factory Method: StaffFactory decides which concrete type to build
                        // (Lecturer / Doctor / Professor) - CollegeUI no longer contains that logic.
                        Lecturer newLecturer = StaffFactory.createLecturer(lecturerName, newLecturerId, newLecturerDegree,
                                newLecturerLevelOfDegrees, newLecturerSalary, null, articlesList, institution);

                        manager.getLecturersData().put(lecturerName, newLecturer);
                        System.out.println("Added!");
                        SystemLogger.getInstance().log("Added lecturer '" + lecturerName + "'");
                    } catch (ValueNotExistException | AlreadyInArrayException | NegativeNumberException e){
                        System.err.println(e.getMessage());
                    }
                    break;
                case 2:
                    try {
                        String committeeName = getStrFromUser("Please enter new committee name: ");
                        String lecturerName = getStrFromUser("Please enter new committee Chair Man: ");
                        manager.isNameInArray(committeeName, manager.getCommitteesData());
                        Lecturer chairMan = manager.getObjectByName(lecturerName, manager.getLecturersData(), "Lecturer");
                        chairMan.getLevelOfDegrees().validateDrOrAbove();
                        String userInputReqDegree = getStrFromUser("Please enter the required degree for the lecturers(BA, MA, DR, PROF):");
                        String requiredDegreeLevel = userInputReqDegree.toUpperCase();
                        requiredDegreeLevel = manager.isLevelOfDegreeExist(requiredDegreeLevel);
                        Committee newCommittee = new Committee(committeeName, new HashSet<>(), requiredDegreeLevel, chairMan);
                        manager.getCommitteesData().put(committeeName, newCommittee);
                        System.out.println("Added!");
                        SystemLogger.getInstance().log("Added committee '" + committeeName + "'");
                    } catch (ValueNotExistException | AlreadyInArrayException | LowDegreeLevelException e) {
                        System.err.println(e.getMessage());
                    }
                    break;
                case 3:
                    try {
                        String lecturerName = getStrFromUser("Please enter lecturer's name to add to a committee: ");
                        String committeeName = getStrFromUser("Please enter desired committee: ");
                        Lecturer lecturer = manager.getObjectByName(lecturerName, manager.getLecturersData(), "Lecturer");
                        Committee committee = manager.getObjectByName(committeeName, manager.getCommitteesData(), "Committee");
                        manager.isNameEqualChairMan(lecturer.getName(), committee.getChairMan().getName());
                        manager.isNameInArray(lecturerName, committee.getArrayOfLecturers());
                        manager.checkIfDegreeLevelMatched(committee, lecturer);
                        committee.getArrayOfLecturers().add(lecturer);
                        lecturer.getFriendInCommittees().add(committee);
                        System.out.println("Added!");
                        SystemLogger.getInstance().log("Added lecturer '" + lecturerName + "' to committee '" + committeeName + "'");
                    } catch (ValueNotExistException | AlreadyInArrayException | EqualException e) {
                        System.err.println(e.getMessage());
                    }
                    break;
                case 4:
                    try {
                        String lecturerName = getStrFromUser("Please Enter the new desired Chair-Man: ");
                        String committeeName = getStrFromUser("Please enter the desired committee: ");
                        Lecturer lecturer = manager.getObjectByName(lecturerName, manager.getLecturersData(), "Lecturer");
                        Committee committee = manager.getObjectByName(committeeName, manager.getCommitteesData(), "Committee");
                        lecturer.getLevelOfDegrees().validateDrOrAbove();
                        committee.getArrayOfLecturers().add(lecturer);
                        committee.setChairMan(lecturer);
                        System.out.println("Chairman updated!");
                        SystemLogger.getInstance().log("Updated chairman of committee '" + committeeName + "' to '" + lecturerName + "'");
                    } catch (ChairmanException | ValueNotExistException e) {
                        System.err.println(e.getMessage());
                    }
                    break;
                case 5:
                    try {
                        String lecturerName = getStrFromUser("Please enter the lecturer you wish to remove: ");
                        String committeeName = getStrFromUser("Please enter the desired committee: ");
                        Lecturer lecturer = manager.getObjectByName(lecturerName, manager.getLecturersData(), "Lecturer");
                        Committee committee = manager.getObjectByName(committeeName, manager.getCommitteesData(), "Committee");
                        if (!committee.getArrayOfLecturers().remove(lecturer)) {
                            throw new ValueNotExistException("Lecturer '" + lecturerName + "' is not in committee '" + committeeName + "'!");
                        }
                        lecturer.getFriendInCommittees().remove(committee);
                        System.out.println("Member has been removed!");
                        SystemLogger.getInstance().log("Removed lecturer '" + lecturerName + "' from committee '" + committeeName + "'");
                    } catch (ValueNotExistException e) {
                        System.err.println(e.getMessage());
                    }
                    break;
                case 6:
                    try {
                        String departmentName = getStrFromUser("Please enter the new department name: ");
                        manager.isNameInArray(departmentName, manager.getDepartmentData());
                        int newStudentsSize = getIntFromUser("PLease enter the amount of students in the department: ");
                        scan.nextLine();
                        manager.isPositive(newStudentsSize);
                        Department newDepartment = new Department(departmentName, new HashSet<>(), newStudentsSize);
                        manager.getDepartmentData().put(departmentName, newDepartment);
                        System.out.println("Added!");
                        SystemLogger.getInstance().log("Added department '" + departmentName + "'");
                    } catch (AlreadyInArrayException | NegativeNumberException e) {
                        System.err.println(e.getMessage());
                    }
                    break;
                case 7:
                    // Facade: hides the average-salary calculation + formatting behind one call.
                    reportsFacade.printAverageSalary(manager, manager.getLecturersData().values(), "all the lecturers");
                    break;
                case 8:
                    try {
                        String departmentName = getStrFromUser("Please enter the department's name: ");
                        Department department = manager.getObjectByName(departmentName, manager.getDepartmentData(), "Department");
                        reportsFacade.printAverageSalary(manager, department.getArrayOfLecturers(), departmentName + "'s lecturers");
                    } catch (ValueNotExistException e) {
                        System.err.println(e.getMessage());
                    }
                    break;
                case 9:
                    System.out.println("How would you like to sort the lecturers?");
                    System.out.println("1. By Name");
                    System.out.println("2. By Salary");
                    int sortChoice9 = getIntFromUser("Enter your choice:");
                    scan.nextLine();

                    // Facade: TreeSet + Comparator construction now lives inside ReportsFacade.
                    if (sortChoice9 == 2) {
                        reportsFacade.printLecturersSortedBySalary(manager.getLecturersData().values());
                    } else {
                        reportsFacade.printLecturersSortedByName(manager.getLecturersData().values());
                    }
                    break;
                case 10:
                    System.out.println("How would you like to sort the committees?");
                    System.out.println("1. By Name");
                    System.out.println("2. By Amount of Lecturers");
                    int sortChoice10 = getIntFromUser("Enter your choice:");
                    scan.nextLine();

                    if (sortChoice10 == 2) {
                        reportsFacade.printCommitteesSortedBySize(manager.getCommitteesData().values());
                    } else {
                        reportsFacade.printCommitteesSortedByName(manager.getCommitteesData().values());
                    }
                    break;
                case 11:
                    try {
                        String lecturerName = getStrFromUser("Please enter the name of the lecturer: ");
                        String departmentName = getStrFromUser("Please enter the name of the department: ");
                        Lecturer lecturer = manager.getObjectByName(lecturerName, manager.getLecturersData(), "Lecturer");
                        Department newDepartment = manager.getObjectByName(departmentName, manager.getDepartmentData(), "Department");
                        if (lecturer.getDepartment() != null && !lecturer.getDepartment().equals("Unknown")) {
                            try {
                                Department oldDepartment = manager.getObjectByName(lecturer.getDepartment(), manager.getDepartmentData(), "Department");
                                oldDepartment.getArrayOfLecturers().remove(lecturer);
                            } catch (ValueNotExistException ignored) {
                            }
                        }
                        lecturer.setDepartment(newDepartment.getName());
                        newDepartment.getArrayOfLecturers().add(lecturer);
                        System.out.println(lecturerName + " added to: " + departmentName +"!");
                        SystemLogger.getInstance().log("Assigned lecturer '" + lecturerName + "' to department '" + departmentName + "'");
                    } catch (ValueNotExistException e) {
                        System.err.println(e.getMessage());
                    }
                    break;
                case 12:
                    try {
                        String lecturerName = getStrFromUser("Please enter name of a Doctor/Professor: ");
                        String secondLecturerName = getStrFromUser("Please enter name of a Doctor/Professor to compare: ");
                        manager.isEqualThrowException(lecturerName, secondLecturerName, "lecturers");
                        Lecturer lecturer1 = manager.getObjectByName(lecturerName, manager.getLecturersData(), "Lecturer");
                        Lecturer lecturer2 = manager.getObjectByName(secondLecturerName, manager.getLecturersData(), "Lecturer");
                        lecturer1.getLevelOfDegrees().validateDrOrAbove();
                        lecturer2.getLevelOfDegrees().validateDrOrAbove();
                        int difference = ((Doctor) lecturer1).compareTo((Doctor) lecturer2);
                        if(difference > 0)
                            System.out.println(lecturerName +" has more articles!");
                        else if(difference < 0)
                            System.out.println(secondLecturerName +" has more articles!");
                        else
                            System.out.println("Both of the lecturers have the same amount of articles!");
                    } catch (ValueNotExistException | LowDegreeLevelException | EqualException e) {
                        System.err.println(e.getMessage());
                    }
                    break;
                case 13:
                    try {
                        String committeeName = getStrFromUser("Please enter name of a committee:");
                        String secondCommitteeName = getStrFromUser("Please enter name of a committee to compare:");
                        manager.isEqualThrowException(committeeName, secondCommitteeName, "committees");
                        CompareByNumOfArticles compareByNumOfArticles = new CompareByNumOfArticles();
                        Committee committee1 = manager.getObjectByName(committeeName, manager.getCommitteesData(), "Committee");
                        Committee committee2 = manager.getObjectByName(secondCommitteeName, manager.getCommitteesData(), "Committee");
                        int differenceInNumOfLecturers = committee1.compareTo(committee2);
                        System.out.println(committee1.getCompareToResult(differenceInNumOfLecturers, committee2.getName()));
                        int differenceInNumOfArticles = compareByNumOfArticles.compare(committee1, committee2);
                        System.out.println(compareByNumOfArticles.getCompareResultMessage(differenceInNumOfArticles, committee1, committee2));
                    } catch (ValueNotExistException | EqualException e) {
                        System.err.println(e.getMessage());
                    }
                    break;
                case 14:
                    try {
                        String committeeName = getStrFromUser("Please enter the desired committee to copy:");
                        Committee originalCommittee = manager.getObjectByName(committeeName, manager.getCommitteesData(), "Committee");
                        if (manager.getCommitteesData().containsKey(committeeName + "-new")) {
                            throw new AlreadyInArrayException("This cloned committee already exists!");
                        }
                        Committee clonedCommittee = originalCommittee.clone();
                        manager.getCommitteesData().put(committeeName + "-new", clonedCommittee);
                        Iterator<Lecturer> clonedLecturersIt = clonedCommittee.getArrayOfLecturers().iterator();
                        while (clonedLecturersIt.hasNext()) {
                            Lecturer lecturer = clonedLecturersIt.next();
                            lecturer.getFriendInCommittees().add(clonedCommittee);
                        }
                        System.out.println("Added!");
                        SystemLogger.getInstance().log("Cloned committee '" + committeeName + "' into '" + committeeName + "-new'");
                    } catch (CloneNotSupportedException | ValueNotExistException | AlreadyInArrayException e) {
                        System.err.println(e.getMessage());
                    }
                    break;
                case 15:
                    // Singleton: SystemLogger.getInstance() always returns the one shared history log.
                    SystemLogger.getInstance().printHistory();
                    break;
            }
        }
    }

    private static String getStrFromUser(String msg) {
        System.out.print(msg);
        return scan.nextLine();
    }

    private static int getIntFromUser(String msg) {
        System.out.println(msg);
        return scan.nextInt();
    }

    public void menuPanel(){
        System.out.println("""

                MENU PANEL:
                Insert '0' to exit panel
                Insert '1' to add a lecturer to college
                Insert '2' to add a committee to college
                Insert '3' to add a lecturer to committee
                Insert '4' to update chairman of a committee
                Insert '5' to remove a lecturer from a specific committee
                Insert '6' to add a department to college
                Insert '7' to show average salaries of all lecturers
                Insert '8' to show average salaries based on specific department
                Insert '9' to show all lecturers info
                Insert '10' to show all committees info
                Insert '11' to add lecturer to a department
                Insert '12' to compare doctors/professors
                Insert '13' to compare between committees
                Insert '14' to create a copy of a committee
                Insert '15' to view system action history
                """
        );
    }
}
