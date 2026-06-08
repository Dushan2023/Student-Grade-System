import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<Student> students = new ArrayList<>();

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        while(true){

            System.out.println("===== Student Grade Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Average Marks");
            System.out.println("5. Exit");

            System.out.print("Enter Choice : ");
            int choice = input.nextInt();

            switch(choice){

                case 1:
                    addStudent(input);
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    searchStudent(input);
                    break;

                case 4:
                    averageMarks();
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }

    public static void addStudent(Scanner input){

        input.nextLine();

        System.out.print("Student ID : ");
        String id = input.nextLine();

        System.out.print("Student Name : ");
        String name = input.nextLine();

        System.out.print("Marks : ");
        double marks = input.nextDouble();

        students.add(new Student(id,name,marks));

        System.out.println("Student Added Successfully");
    }

    public static void displayStudents(){

        for(Student s : students){

            System.out.println("\nID : " + s.getStudentId());
            System.out.println("Name : " + s.getStudentName());
            System.out.println("Marks : " + s.getMarks());
        }
    }

    public static void searchStudent(Scanner input){

        input.nextLine();

        System.out.print("Enter Student ID : ");
        String id = input.nextLine();

        for(Student s : students){

            if(s.getStudentId().equals(id)){

                System.out.println("Found");
                System.out.println("Name : " + s.getStudentName());
                System.out.println("Marks : " + s.getMarks());
                return;
            }
        }

        System.out.println("Student Not Found");
    }
	
	public static void averageMarks(){
           int x ;
        if(students.size()==0){
            System.out.println("No Students");
            return;
        }

        double total = 0;

        for(Student s : students){
            total += s.getMarks();
        }

        System.out.println("Average = " + total/students.size());
    }
}

// I finished this project 