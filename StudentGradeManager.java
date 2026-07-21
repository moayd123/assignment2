import java.util.Scanner;

public class StudentGradeManager {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] studentNames = new String[5];
        double[][] studentGrades = new double[5][3];
        String[] subjects = {"Subject 1", "Subject 2", "Subject 3"};

        System.out.println("--- Student Data Input ---");
        for (int i = 0; i < 5; i++) {
            System.out.print("\nEnter name for Student " + (i + 1) + ": ");
            studentNames[i] = input.nextLine();

            for (int j = 0; j < 3; j++) {
                while (true) {
                    System.out.print("Enter grade for " + subjects[j] + ": ");
                    double grade = input.nextDouble();

                    if (grade >= 0 && grade <= 100) {
                        studentGrades[i][j] = grade;
                        break; 
                    } else {
                        System.out.println("Invalid grade. Grades must be between 0 and 100.");
                    }
                }
            }
            input.nextLine(); 
        }

       
        int choice;
        while (true) {
            displayMenu();
            choice = input.nextInt();
            input.nextLine(); 

            if (choice == 0) {
                System.out.println("Thank you for using Student Grade Management System. Goodbye!");
                break;
            }

            switch (choice) {
                case 1:
                    showAllStudentsNames(studentNames);
                    break;
                case 2:
                    showAllStudentsGrades(studentNames, studentGrades, subjects);
                    break;
                case 3:
                    searchStudentByName(studentNames, studentGrades, subjects, input);
                    break;
                case 4:
                    countPassedStudents(studentNames, studentGrades);
                    break;
                case 5:
                    showSubjectAnalytics(studentGrades, subjects);
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        input.close();
    }

    public static void displayMenu() {
        System.out.println("\n= MAIN MENU =");
        System.out.println("1. Show All Students Names");
        System.out.println("2. Show All Students Grades & Letters");
        System.out.println("3. Search Student by Name");
        System.out.println("4. Count Passed Students");
        System.out.println("5. Show Subject Analytics (Average & Highest) [Bonus]");
        System.out.println("0. Exit");
        System.out.println("===");
        System.out.print("Choose an option: ");
    }

    // 1. دالة عرض أسماء الطلاب فقط
    public static void showAllStudentsNames(String[] names) {
        System.out.println("\n--- Registered Students ---");
        for (int i = 0; i < names.length; i++) {
            System.out.println((i + 1) + ". " + names[i]);
        }
    }

    public static void showAllStudentsGrades(String[] names, double[][] grades, String[] subjects) {
        System.out.println("\n--- Students Grades Report ---");
        for (int i = 0; i < names.length; i++) {
            System.out.println("\nStudent: " + names[i]);
            for (int j = 0; j < 3; j++) {
                double g = grades[i][j];
                char letterGrade = getLetterGrade(g); 
                System.out.printf("   - %s: %.1f -> [ %c ]\n", subjects[j], g, letterGrade);
            }
        }
    }

    public static void searchStudentByName(String[] names, double[][] grades, String[] subjects, Scanner input) {
        System.out.print("\nEnter the student name to search: ");
        String searchName = input.nextLine();
        boolean found = false;

        for (int i = 0; i < names.length; i++) {
            if (names[i].equalsIgnoreCase(searchName)) {
                found = true;
                System.out.println("\n✅ Student Found!");
                System.out.println("Name: " + names[i]);
                for (int j = 0; j < 3; j++) {
                    double g = grades[i][j];
                    System.out.printf("   - %s: %.1f (%c)\n", subjects[j], g, getLetterGrade(g));
                }
                break; 
            }
        }

        if (!found) {
            System.out.println(" Student not found.");
        }
    }

   
    public static void countPassedStudents(String[] names, double[][] grades) {
        int passedCount = 0;

        for (int i = 0; i < names.length; i++) {
            boolean passedAll = true;
            for (int j = 0; j < 3; j++) {
                if (grades[i][j] < 50) {
                    passedAll = false; 
                    break;
                }
            }
            if (passedAll) {
                passedCount++;
            }
        }

        System.out.println("\n--- Passing Analysis ---");
        System.out.println("Number of students who passed all subjects (Grade >= 50): " + passedCount);
    }


    public static void showSubjectAnalytics(double[][] grades, String[] subjects) {
        System.out.println("\n--- Subject Analytics Dashboard ---");
        
        for (int j = 0; j < 3; j++) {
            double sum = 0;
            double highest = grades[0][j]; 

            for (int i = 0; i < 5; i++) {
                sum += grades[i][j];
                if (grades[i][j] > highest) {
                    highest = grades[i][j]; 
                }
            }

            double average = sum / 5;
            System.out.printf("\n%s:\n", subjects[j]);
            System.out.printf("   - Class Average : %.2f\n", average);
            System.out.printf("   - Highest Grade : %.1f (%c)\n", highest, getLetterGrade(highest));
        }
    }

    public static char getLetterGrade(double grade) {
        if (grade >= 85) return 'A';
        else if (grade >= 75) return 'B';
        else if (grade >= 65) return 'C';
        else if (grade >= 50) return 'D';
        else return 'F';
    }
}
