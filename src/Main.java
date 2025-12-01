public class Main {
    public static void main(String[] args) {

        System.out.println("===== CREATE STUDENTS =====");
        Student s1 = new Student();
        Student s2 = new Student("Juan", "Informatics", 2022);
        Student s3 = new Student("Budi", "Information System", 2020);

        s1.setName("Andi");
        s1.setMajor("Computer Science");
        s1.setEnrollmentYear(2019);

        s1.updateGPA(3.8);
        s2.updateGPA(3.2);
        s3.updateGPA(2.4);

        System.out.println("\n===== CREATE COURSES =====");
        Course c1 = new Course("CS101", "Algorithms", 3, "Dr. Rudi");
        Course c2 = new Course("DB202", "Database Systems", 4, "Ms. Lina");
        Course c3 = new Course("MTK001", "Calculus", 2, "Prof. Sinta");
        Course c4 = new Course("AI303", "Artificial Intelligence", 3, "Dr. Bima");

        System.out.println("\n===== CREATE GRADES =====");
        Grade g1 = new Grade(s1, c1, 90);
        Grade g2 = new Grade(s1, c2, 78);
        Grade g3 = new Grade(s2, c1, 82);
        Grade g4 = new Grade(s2, c3, 65);
        Grade g5 = new Grade(s3, c4, 58);
        Grade g6 = new Grade(s3, c2, 40);

        System.out.println("\n===== DISPLAY ALL STUDENTS =====");
        s1.displayInfo();
        s2.displayInfo();
        s3.displayInfo();

        System.out.println("\n===== DISPLAY ALL COURSES =====");
        c1.displayCourseInfo();
        c2.displayCourseInfo();
        c3.displayCourseInfo();
        c4.displayCourseInfo();

        System.out.println("\n===== DISPLAY ALL GRADES =====");
        g1.displayGrade();
        g2.displayGrade();
        g3.displayGrade();
        g4.displayGrade();
        g5.displayGrade();
        g6.displayGrade();

        System.out.println("\n===== STATIC SUMMARY =====");
        System.out.println("Total Students : " + Student.getTotalStudents());
        System.out.println("Total Courses  : " + Course.getTotalCourses());

        System.out.println("\n===== TOP STUDENT =====");
        Student top = s1;
        if (s2.getGpa() > top.getGpa()) top = s2;
        if (s3.getGpa() > top.getGpa()) top = s3;

        System.out.println("Mahasiswa dengan GPA tertinggi:");
        top.displayInfo();

        System.out.println("\n===== TEST VALIDATION =====");
        s1.setEnrollmentYear(2030);
        c1.setCredits(10);
        s1.setName("");
    }
}
