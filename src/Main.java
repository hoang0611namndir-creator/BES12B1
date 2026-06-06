import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Staff> list = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== STAFF MANAGEMENT =====");
            System.out.println("1. Add");
            System.out.println("2. Display");
            System.out.println("3. Update");
            System.out.println("4. Delete");
            System.out.println("5. Exit");
            System.out.print("Choose: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    System.out.println("1. Lecturer");
                    System.out.println("2. Admin Staff");
                    System.out.print("Choose type: ");
                    int type = Integer.parseInt(sc.nextLine());

                    System.out.print("ID: ");
                    int id = Integer.parseInt(sc.nextLine());

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Base Salary: ");
                    double salary = Double.parseDouble(sc.nextLine());

                    if (type == 1) {
                        System.out.print("Teaching Hours: ");
                        int hours =
                                Integer.parseInt(sc.nextLine());

                        list.add(
                                new Lecturer(
                                        id, name, salary, hours));
                    } else {
                        System.out.print("Bonus: ");
                        double bonus =
                                Double.parseDouble(sc.nextLine());

                        list.add(
                                new AdminStaff(
                                        id, name, salary, bonus));
                    }

                    System.out.println("Added!");
                    break;

                case 2:

                    if (list.isEmpty()) {
                        System.out.println("No data.");
                    } else {

                        for (Staff s : list) {

                            System.out.println(s);

                            // Đa hình
                            System.out.println(
                                    "Salary = "
                                            + s.calculateTotalSalary());
                            if (s instanceof ICapability){
                            ((ICapability) s).checkPerformance();}

                            System.out.println("----------------");
                        }
                    }
                    break;

                case 3:

                    System.out.print("Enter ID: ");
                    int updateId = Integer.parseInt(sc.nextLine());

                    boolean found = false;

                    for (Staff s : list) {

                        if (s.getId() == updateId) {

                            System.out.print("New Name: ");
                            s.setName(sc.nextLine());

                            System.out.print(
                                    "New Base Salary: ");
                            s.setBaseSalary(
                                    Double.parseDouble(
                                            sc.nextLine()));

                            if (s instanceof Lecturer) {

                                Lecturer lec =
                                        (Lecturer) s;

                                System.out.print(
                                        "New Teaching Hours: ");

                                lec.setTeachingHours(
                                        Integer.parseInt(
                                                sc.nextLine()));
                            }

                            if (s instanceof AdminStaff) {

                                AdminStaff ad =
                                        (AdminStaff) s;

                                System.out.print(
                                        "New Bonus: ");

                                ad.setBonus(
                                        Double.parseDouble(
                                                sc.nextLine()));
                            }

                            found = true;
                            System.out.println("Updated!");
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Not found.");
                    }

                    break;

                case 4:

                    System.out.print("Enter ID: ");
                    int deleteId = Integer.parseInt(sc.nextLine());

                    boolean removed =
                            list.removeIf(
                                    s -> s.getId()
                                            == deleteId);

                    if (removed) {
                        System.out.println("Deleted!");
                    } else {
                        System.out.println("Not found.");
                    }

                    break;

                case 5:
                    System.out.println("Exit...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);
    }
}