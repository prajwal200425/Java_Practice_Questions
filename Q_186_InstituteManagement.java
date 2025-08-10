
import java.util.*;

class Course {
    int id;
    String name;

    public Course(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class EnQuiry {
    int enQuiryId;
    String studentName;
    int courseId;
    boolean isAdmitted;

    public EnQuiry(int enQuiryId, String studentName, int courseId) {
        this.enQuiryId = enQuiryId;
        this.studentName = studentName;
        this.courseId = courseId;
        this.isAdmitted = false;
    }
}

class Admission {
    int enQuiryId;
    String studentName;
    int courseId;

    public Admission(int enQuiryId, String studentName, int courseId) {
        this.enQuiryId = enQuiryId;
        this.studentName = studentName;
        this.courseId = courseId;
    }
}

class Batch {
    int batchId;
    String batchName;
    int courseId;
    List<Admission> students = new ArrayList<>();

    public Batch(int batchId, String batchName, int courseId) {
        this.batchId = batchId;
        this.batchName = batchName;
        this.courseId = courseId;
    }
}

public class Q_186_InstituteManagement {
    static Scanner sc = new Scanner(System.in);
    static Course[] courses = new Course[3];
    static EnQuiry[] enQuiries = new EnQuiry[10];
    static Admission[] admissions = new Admission[10];
    static Batch batch = null;
    static int courseCount = 0, enQuiryCount = 0, admissionCount = 0;

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1. Add Courses\n2. Take EnQuiry\n3. Enroll for Admission\n4. Allocate Batch");
            System.out.println("5. View All Courses\n6. View Course-Wise Students\n7. View Batch-Wise Students");
            System.out.println("8. View All EnQuiries\n9. View All Admissions\n10. View Cancelled EnQuiries\n11. Exit");
            int choice = sc.nextInt();

            switch (choice) {
                case 1: addCourses(); break;
                case 2: takeEnQuiry(); break;
                case 3: enrollAdmission(); break;
                case 4: allocateBatch(); break;
                case 5: viewCourses(); break;
                case 6: viewCourseWiseStudents(); break;
                case 7: viewBatchWiseStudents(); break;
                case 8: viewAllEnQuiries(); break;
                case 9: viewAllAdmissions(); break;
                case 10: viewCancelledEnQuiries(); break;
                case 11: return;
                default: System.out.println("Invalid Choice!");
            }
        }
    }

    static void addCourses() {
        for (int i = 0; i < 3; i++) {
            System.out.print("Enter Course ID: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Course Name: ");
            String name = sc.nextLine();
            courses[courseCount++] = new Course(id, name);
        }
    }

    static void takeEnQuiry() {
        for (int i = 0; i < 10; i++) {
            System.out.print("Enter EnQuiry ID: ");
            int eid = sc.nextInt();
            if (isDuplicateEnQuiryId(eid)) {
                System.out.println("Duplicate EnQuiry ID!");
                i--;
                continue;
            }
            sc.nextLine();
            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();
            viewCourses();
            System.out.print("Enter Course ID: ");
            int cid = sc.nextInt();
            enQuiries[enQuiryCount++] = new EnQuiry(eid, name, cid);
        }
    }

    static boolean isDuplicateEnQuiryId(int id) {
        for (int i = 0; i < enQuiryCount; i++) {
            if (enQuiries[i].enQuiryId == id)
                return true;
        }
        return false;
    }

    static void enrollAdmission() {
        for (int i = 0; i < enQuiryCount; i++) {
            EnQuiry e = enQuiries[i];
            if (!e.isAdmitted) {
                System.out.println("EnQuiry ID: " + e.enQuiryId + ", Name: " + e.studentName);
            }
        }
        System.out.print("Enter EnQuiry ID to admit: ");
        int id = sc.nextInt();
        for (int i = 0; i < enQuiryCount; i++) {
            if (enQuiries[i].enQuiryId == id && !enQuiries[i].isAdmitted) {
                enQuiries[i].isAdmitted = true;
                admissions[admissionCount++] = new Admission(id, enQuiries[i].studentName, enQuiries[i].courseId);
                System.out.println("Admission Successful.");
                return;
            }
        }
        System.out.println("Invalid or already admitted EnQuiry ID.");
    }

    static void allocateBatch() {
        System.out.print("Enter Batch ID: ");
        int bid = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Batch Name: ");
        String bname = sc.nextLine();
        viewCourses();
        System.out.print("Enter Course ID to assign batch: ");
        int cid = sc.nextInt();

        batch = new Batch(bid, bname, cid);
        for (int i = 0; i < admissionCount; i++) {
            if (admissions[i].courseId == cid)
                batch.students.add(admissions[i]);
        }
        System.out.println("Batch allocated.");
    }

    static void viewCourses() {
        System.out.println("Available Courses:");
        for (int i = 0; i < courseCount; i++) {
            System.out.println("ID: " + courses[i].id + ", Name: " + courses[i].name);
        }
    }

    static void viewCourseWiseStudents() {
        viewCourses();
        System.out.print("Enter Course ID: ");
        int cid = sc.nextInt();
        for (int i = 0; i < admissionCount; i++) {
            if (admissions[i].courseId == cid) {
                System.out.println("Student: " + admissions[i].studentName);
            }
        }
    }

    static void viewBatchWiseStudents() {
        if (batch == null) {
            System.out.println("No Batch Allocated Yet.");
            return;
        }
        System.out.println("Batch ID: " + batch.batchId + ", Name: " + batch.batchName);
        for (Admission a : batch.students) {
            System.out.println("Student: " + a.studentName);
        }
    }

    static void viewAllEnQuiries() {
        for (int i = 0; i < enQuiryCount; i++) {
            EnQuiry e = enQuiries[i];
            System.out.println("ID: " + e.enQuiryId + ", Name: " + e.studentName + ", Course ID: " + e.courseId + ", Status: " + (e.isAdmitted ? "Admitted" : "Pending"));
        }
    }

    static void viewAllAdmissions() {
        for (int i = 0; i < admissionCount; i++) {
            Admission a = admissions[i];
            System.out.println("EnQuiry ID: " + a.enQuiryId + ", Student: " + a.studentName + ", Course ID: " + a.courseId);
        }
    }

    static void viewCancelledEnQuiries() {
        for (int i = 0; i < enQuiryCount; i++) {
            if (!enQuiries[i].isAdmitted) {
                System.out.println("EnQuiry ID: " + enQuiries[i].enQuiryId + ", Student: " + enQuiries[i].studentName);
            }
        }
    }
}
