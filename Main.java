public class Main {

    public static void main(String[] args){

        int n = Helper.readPositiveInt("Enter number of students: ");
        Student[] students = new Student[n];

        for(int i = 0; i < n; i++){
            System.out.println("\n--- Student " + (i + 1) + " ---");
            int id = Helper.readUniqueId(students);
            String name = Helper.readString("Name: ");
            double math = Helper.readGrade("Math grade (0-100): ");
            double science = Helper.readGrade("Science grade (0-100): ");
            students[i] = new Student(id, name, math, science);
        }

        menu: while(true){
            printMenu();
            int choice = Helper.readInt(": ");
            switch(choice){
                case 1 -> Helper.displayAll(students);
                case 2 -> Helper.searchById(students);
                case 3 -> Helper.updateGrades(students);
                case 4 -> Helper.displayHighestAverage(students);
                case 5 -> Helper.displayPassed(students);
                case 6 -> Helper.displayPassFailTotals(students);
                case 7 -> Helper.displaySortedByAverage(students);
                case 0 -> {
                    System.out.println("Goodbye!");
                    break menu;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    public static void printMenu(){
        System.out.print("""

                ====== Student Grade Manager ======
                1. Display all students
                2. Search by ID
                3. Update grades
                4. Highest average
                5. Display passed students
                6. Pass/fail totals
                7. Sort by average (bonus)
                0. Exit
                ===================================
                """);
    }
}
