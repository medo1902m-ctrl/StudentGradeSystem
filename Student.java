public class Student {

    private final int id;
    private String name;
    private double mathGrade, scienceGrade;

    private static int studentCount = 0;

    // Chained constructor: both grades start at 0
    public Student(int id, String name){
        this(id, name, 0.0, 0.0);
    }

    // Main constructor: the only place where studentCount is incremented
    public Student(int id, String name, double mathGrade, double scienceGrade){
        this.id = id;
        this.name = name;
        setMathGrade(mathGrade);
        setScienceGrade(scienceGrade);
        studentCount++;
    }

    public static int getStudentCount(){
        return studentCount;
    }

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public double getMathGrade(){
        return mathGrade;
    }

    public double getScienceGrade(){
        return scienceGrade;
    }

    public void setMathGrade(double mathGrade){
        if(mathGrade >= 0 && mathGrade <= 100){
            this.mathGrade = mathGrade;
        }
        else{
            System.out.println("Invalid math grade (must be from 0 to 100). Previous grade kept.");
        }
    }

    public void setScienceGrade(double scienceGrade){
        if(scienceGrade >= 0 && scienceGrade <= 100){
            this.scienceGrade = scienceGrade;
        }
        else{
            System.out.println("Invalid science grade (must be from 0 to 100). Previous grade kept.");
        }
    }

    public double getAverage(){
        return (mathGrade + scienceGrade) / 2;
    }

    public String getStatus(){
        return (getAverage() >= 60) ? "Pass" : "Fail";
    }

    public void displayInfo(){
        System.out.printf("ID: %d | Name: %s | Math: %.1f | Science: %.1f | Average: %.2f | Status: %s%n",
                id, name, mathGrade, scienceGrade, getAverage(), getStatus());
    }
}
