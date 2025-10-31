import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the NI program! ");

        System.out.print("Enter the name of an Employee: "); //Choosing an employee to calculate their NI payment amount
        String nameOfEmployee = scanner.nextLine();

        System.out.print("Enter the NI number of that Employee: ");
        String employeeNINum = scanner.nextLine();
        NIRecord recordOfEmployee = new NIRecord(nameOfEmployee, employeeNINum);   // Create a National Insurance new record for the employee



        while (true) {
            System.out.print("Enter the name of an Employer (or press Q to finish): ");
            String employersName = scanner.nextLine();

            if (employersName.equals("Q") || employersName.equals("q")) {
                break;
            }

            System.out.print("Enter total payment amount (made to the Employee): ");

            double payment = scanner.nextDouble();
            scanner.nextLine();

            Employment newJob = new Employment(employersName, payment);
            recordOfEmployee.addEmployment(newJob);
        }


        double totalNI = recordOfEmployee.getTotalNI();
        boolean recievedStamps = recordOfEmployee.meetsCriteria();

        System.out.println("National Insurance that is due: " +  totalNI);

        if (recievedStamps) {
            System.out.println("The Employee has got their stamps.");

        } else {
            System.out.println("The Employee does not have their stamps.");
        }

        System.out.println("Goodbye");

    }
}