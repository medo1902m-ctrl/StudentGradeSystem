import java.util.Scanner;

public class Helper {

    static Scanner in = new Scanner(System.in);


    public static int readInt(String message){
        System.out.print(message);
        return Integer.parseInt(in.nextLine());
    }

    public static double readDouble(String message){
        System.out.print(message);
        return Double.parseDouble(in.nextLine());
    }

    public static String readString(String message){
        System.out.print(message);
        return in.nextLine();
    }

    public static int readPositiveInt(String message){
        int n = readInt(message);
        while(n <= 0){
            System.out.println("Number must be positive.");
            n = readInt(message);
        }
        return n;
    }

    public static double readGrade(String message){
        double grade = readDouble(message);
        while(grade < 0 || grade > 100){
            System.out.println("Grade must be from 0 to 100.");
            grade = readDouble(message);
        }
        return grade;
    }

    public static int readUniqueId(Student[] students){
        int id = readInt("ID: ");
        while(findStudentById(students, id) != null){
            System.out.println("This ID is already used.");
            id = readInt("Enter another ID: ");
        }
        return id;
    }


    public static Student findStudentById(Student[] students, int id){
        for(int i = 0; i < students.length; i++){
            if(students[i] != null && students[i].getId() == id){
                return students[i];
            }
        }
        return null;
    }


    public static void displayAll(Student[] students){
        System.out.println("Registered students: " + Student.getStudentCount());
        for(int i = 0; i < students.length; i++){
            students[i].displayInfo();
        }
    }

    public static void searchById(Student[] students){
        int id = readInt("Enter student ID: ");
        Student s = findStudentById(students, id);
        if(s != null){
            s.displayInfo();
        }
        else{
            System.out.println("Student not found.");
        }
    }

    public static void updateGrades(Student[] students){
        int id = readInt("Enter student ID: ");
        Student s = findStudentById(students, id);
        if(s == null){
            System.out.println("Student not found.");
            return;
        }
        s.setMathGrade(readGrade("New math grade: "));
        s.setScienceGrade(readGrade("New science grade: "));
        System.out.println("Grades updated.");
    }

    public static void displayHighestAverage(Student[] students){
        Student best = students[0];
        for(int i = 1; i < students.length; i++){
            if(students[i].getAverage() > best.getAverage()){
                best = students[i];
            }
        }
        System.out.println("Highest average:");
        best.displayInfo();
    }

    public static void displayPassed(Student[] students){
        boolean found = false;
        for(int i = 0; i < students.length; i++){
            if(students[i].getAverage() >= 60){
                students[i].displayInfo();
                found = true;
            }
        }
        if(!found){
            System.out.println("No students passed");
        }
    }

    public static void displayPassFailTotals(Student[] students){
        int passed = 0, failed = 0;
        for(int i = 0; i < students.length; i++){
            if(students[i].getStatus().equals("Pass")){
                passed++;
            }
            else{
                failed++;
            }
        }
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }

    public static void displaySortedByAverage(Student[] students){
        Student[] sorted = new Student[students.length];
        for(int i = 0; i < students.length; i++){
            sorted[i] = students[i];
        }

        for(int i = 0; i < sorted.length - 1; i++){
            for(int j = 0; j < sorted.length - 1 - i; j++){
                if(sorted[j].getAverage() < sorted[j + 1].getAverage()){
                    Student temp = sorted[j];
                    sorted[j] = sorted[j + 1];
                    sorted[j + 1] = temp;
                }
            }
        }

        for(int i = 0; i < sorted.length; i++){
            sorted[i].displayInfo();
        }
    }
}
