package main;
import model.Intern;
import java.util.*;
import util.FileUtil;

public class MainApp {
    
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("----------Intern Task Tracker Started----------");
            System.out.println("1.Add Intern");
            System.out.println("2.View Interns");
            System.out.println("3.Mark Attendance");
            System.out.println("4.View Attendance");
            System.out.println("5.Exit");
            System.out.println("Enter your choice: ");

            int choice=sc.nextInt();

            if(choice==1){
                System.out.println("Enter Intern ID : ");
                int id=sc.nextInt();
                sc.nextLine();

                System.out.println("Enter Intern Name : ");
                String name=sc.nextLine();

                Intern intern= new Intern(id,name);
                FileUtil.writeToFile("data/intern.txt",name,id);
                System.out.println("Intern Added : ");
                System.out.println(intern.Tofilestring());

            }
            else if(choice==2){
                FileUtil.readFromfile("data/intern.txt");
            }
            else if (choice == 3) {

    System.out.print("Enter Intern ID: ");
    int id = sc.nextInt();
    sc.nextLine();

    System.out.print("Enter Date (YYYY-MM-DD): ");
    String date = sc.nextLine();

    System.out.print("Enter Status (PRESENT/ABSENT): ");
    String status = sc.nextLine();

    // VALIDATION STEP
    if (FileUtil.attendanceExists("data/attendance.txt", id, date)) {
        System.out.println("Attendance already marked for this intern on this date.");
        continue; // goes back to menu
    }

    // WRITE ONLY IF VALID
    FileUtil.writeAttendance("data/attendance.txt", date, id, status);
    System.out.println("Attendance marked successfully.");
}

            else if(choice==4){
                FileUtil.readAttendance("data/attendance.txt");
            }
            else if(choice==5){
                System.out.println("Exiting...");
                break;
            }
            else{
                System.out.println("Invalid choice...");
                System.out.println("Try Again...");
            }
        }
        sc.close();
        
    }
}
