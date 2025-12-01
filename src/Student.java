public class Student {
    private String studentId;
    private String name;
    private String major;
    private int enrollmentYear;
    private double gpa;

    private static int totalStudents = 0;

    public Student() {
        totalStudents++;
        this.studentId = "STD" + String.format("%03d", totalStudents);
        this.name = "Unknown";
        this.major = "Unknown";
        this.enrollmentYear = 2020;
        this.gpa = 0.0;
    }

    public Student(String name, String major, int enrollmentYear) {
        totalStudents++;
        this.studentId = "STD" + String.format("%03d", totalStudents);

        setName(name);
        setMajor(major);
        setEnrollmentYear(enrollmentYear);
        this.gpa = 0.0;
    }


    public void displayInfo() {
        System.out.println("Student ID     : " + studentId);
        System.out.println("Name           : " + name);
        System.out.println("Major          : " + major);
        System.out.println("Enrollment Year: " + enrollmentYear);
        System.out.println("GPA            : " + gpa);
        System.out.println("Status         : " + getStudentStatus());
        System.out.println("Study Duration : " + getStudyDuration() + " years\n");
    }

    public void updateGPA(double newGPA) {
        if (newGPA < 0.0 || newGPA > 4.0) {
            System.out.println("Error: GPA harus 0.0 - 4.0!");
            return;
        }
        this.gpa = newGPA;
    }

    // Student status
    public String getStudentStatus() {
        if (gpa >= 3.5) return "Cumlaude";
        if (gpa >= 3.0) return "Sangat Memuaskan";
        if (gpa >= 2.5) return "Memuaskan";
        return "Perlu Peningkatan";
    }

    public int getStudyDuration() {
        return 2025 - enrollmentYear;
    }

    // Static getter
    public static int getTotalStudents() {
        return totalStudents;
    }

    public String getStudentId() { return studentId; }
    public String getName() { return name; }

    public void setName(String name) {
        if (name == null || name.isEmpty()) {
            System.out.println("Error: Name tidak boleh kosong!");
            return;
        }
        this.name = name;
    }

    public String getMajor() { return major; }

    public void setMajor(String major) {
        if (major == null || major.isEmpty()) {
            System.out.println("Error: Major tidak boleh kosong!");
            return;
        }
        this.major = major;
    }

    public int getEnrollmentYear() { return enrollmentYear; }

    public void setEnrollmentYear(int year) {
        if (year < 2015 || year > 2025) {
            System.out.println("Error: Enrollment year harus 2015-2025!");
            return;
        }
        this.enrollmentYear = year;
    }

    public double getGpa() { return gpa; }

    public void setGpa(double gpa) {
        updateGPA(gpa);
    }
}
