package Java_Day_04;

class StudentProfile {

    String fullName;
    int rollNum;
    float examScore;

    // Constructor with three parameters
    StudentProfile(String fullName, int rollNum, float examScore) {
        this.fullName = fullName;
        this.rollNum = rollNum;
        this.examScore = examScore;
    }

    // Constructor with two parameters
    StudentProfile(String fullName, int rollNum) {
        this.fullName = fullName;
        this.rollNum = rollNum;
        this.examScore = 0.0f;
    }

    // Display grade
    void reportCard() {
        if (examScore >= 90) {
            System.out.println("Grade - A");
        } else if (examScore >= 75) {
            System.out.println("Grade - B");
        } else if (examScore >= 50) {
            System.out.println("Grade - C");
        } else {
            System.out.println("Grade - F");
        }
    }

    // Display student information
    void displayInfo() {
        System.out.println("Name - " + fullName);
        System.out.println("Roll Number - " + rollNum);
        System.out.println("Score - " + examScore);
    }
}

public class AcademyAdmission {

    public static void main(String[] args) {

        StudentProfile s1 = new StudentProfile("Gauri", 1, 87.5f);
        StudentProfile s2 = new StudentProfile("Khushi", 30);

        System.out.println("----- Student 1 -----");
        s1.displayInfo();
        s1.reportCard();

        System.out.println();

        System.out.println("----- Student 2 -----");
        s2.displayInfo();
        s2.reportCard();
    }
}
