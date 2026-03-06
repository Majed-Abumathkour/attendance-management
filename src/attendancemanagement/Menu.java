package attendancemanagement;

import attendancemanagement.User;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.InputMismatchException;

public class Menu extends User {

    private int login = 0;

    private boolean repeat = true;

    public static int enterNumber(String text) {
        System.out.println(text);
        try {
            int number = scan.nextInt();
            return number;
        } catch (InputMismatchException e) {
            scan.nextLine();
            System.out.println("You can only enter Integer values here. !!!\n"
                    + "any value like letters (A a), characters (/ * %) or fractional numbers (5.5  2.0) will be rejected. 🤢🤢");
            return enterNumber(text);
        }
    }

    public static String truePhoneNumber(String phoneNumber) {
        try {
            int number = Integer.parseInt(phoneNumber);
            if (number < 0) {
                System.out.println("you can't assign a negative value to a phone number");
                String phoneNum = scan.next();
                return truePhoneNumber(phoneNum);
            }
            return phoneNumber;
        } catch (NumberFormatException e) {
            System.out.println("Please1, Enter an Integer number"
                    + "\nEnter phone number :");
        }
        String phoneNum = scan.next();
        return truePhoneNumber(phoneNum);
    }

    public static int enterId() {
        try {
            System.out.println("Enter ID: ");
            int id = scan.nextInt();
            if (id < 0) { /*check if the Id has a negative value, and refuse it if it was.*/
                System.out.println("This input can't be negative!!");
                scan.nextLine();
                return enterId();
            } else if (String.valueOf(id).length() != 9) {/*refuse any id does not have a length 9*/
                System.out.println("This Id is wrong, the length of the id must be 9.");
                scan.nextLine();
                return enterId();
            }
            return id;
        } catch (InputMismatchException e) {
            scan.nextLine();
            System.out.println("You can only enter Integer values here. !!!\n"
                    + "any value like letters (A a), characters (/ * %) or fractional numbers (5.5  2.0) will be rejected. 🤢🤢");
            return enterId();
        }
    }

    public String enterPassword() {
        System.out.println("Enter Password:");
        String password = scan.next();
        return password;
    }
// from

    public void mainMenu() throws IOException {
        login = enterNumber(">>>>> Login Screen <<<<<\n"
                + "1- Login as Admin\n"
                + "2- Login as Manager\n"
                + "3- Login as Employee\n"
                + "4- About System\n"
                + "5- Save and Exit.");
        switch (login) {
            case 1:
                adminMenu(enterId(), enterPassword());
                break;
            case 2:
                managerMenu(enterId(), enterPassword());
                break;
            case 3:
                employeeMenu(enterId(), enterPassword());
                break;
            case 4:
                aboutMenu();
                break;
            case 5:
                File usersFile = new File("usersFile.txt");
                File holidies = new File("holidies.txt");
                usersFile.createNewFile();
                holidies.createNewFile();
                FileOutputStream fosToUsersFile = new FileOutputStream(usersFile);
                FileOutputStream fosToHolidies = new FileOutputStream(holidies);
                ObjectOutputStream oosToUsersFile = new ObjectOutputStream(fosToUsersFile);
                ObjectOutputStream oosToHolidies = new ObjectOutputStream(fosToHolidies);
                oosToUsersFile.writeObject(User.getArr());
                oosToUsersFile.writeObject(Holiday.getHolidaies());
                oosToUsersFile.flush();
                oosToHolidies.flush();
                fosToUsersFile.flush();
                fosToHolidies.flush();
                oosToUsersFile.close();
                oosToHolidies.close();
                fosToUsersFile.close();
                fosToHolidies.close();
                System.exit(0);
            default:
                System.out.println("Enter a valid Number!!\n");
                mainMenu();
                break;
        }
    }

    public void adminMenu(int id, String password) throws IOException {
        for (Object obj : arr) {
            if (obj instanceof Admin) {
                if (id == ((Admin) obj).getId() && password.equals(((Admin) obj).getPassword())) {
                    login = enterNumber(">>>>> Admin <<<<<\n"
                            + "1- Add Manager.\n"
                            + "2- Update Manager.\n"
                            + "3- Delete Manager.\n"
                            + "4- Search about Manager.\n"
                            + "5- Report about Manager.\n"
                            + "6- Report about All Managers.\n"
                            + "7- Holiday requests.\n"
                            + "8- Deactivates & Activate Manager.\n"
                            + "9- Get Manager count and Employee count.\n"
                            + "10- Exit.");
                    switch (login) {
                        case 1:
                            ((Admin) obj).addManager();
                            adminMenu(id, password);
                            break;
                        case 2:
                            System.out.println(">>>>> Update Manager <<<<<");
                            int updateID = enterNumber("Enter Manager ID:");
                            System.out.println("Enter New Password:");
                            String newPassword = scan.next();
                            ((Admin) obj).updateManager(updateID, newPassword);
                            adminMenu(id, password);
                            break;
                        case 3:
                            System.out.println(">>>>> Delete Manager <<<<<");
                            int deleteID = enterNumber("Enter Manager ID:");
                            ((Admin) obj).deleteManager(deleteID);
//                            delete the holidays
                            adminMenu(id, password);
                            break;
                        case 4:
                            System.out.println(">>>>> Search about Manager <<<<<");
                            int searchID = enterNumber("Enter Manager ID:");
                            ((Admin) obj).searchAboutManager(searchID);
                            adminMenu(id, password);
                            break;
                        case 5:
                            System.out.println(">>>>> Report about Manager <<<<<\n"
                                    + "Enter ID or Name:");
                            String reportInput = scan.next();
                            try {
                                int reportNum = Integer.parseInt(reportInput);//if a string(the name) has token here as parpmeter, that will cause the exception             
                                ((Admin) obj).reportAboutManager(reportNum);
                            } catch (NumberFormatException e) {
                                ((Admin) obj).reportAboutManager(reportInput);
                            }
                            adminMenu(id, password);
                            break;
                        case 6:
                            ((Admin) obj).reportAboutAllManagers();
                            adminMenu(id, password);
                            break;
                        case 7:
                            do {
                                int number = enterNumber(">>>>>  Holiday requests  <<<<<\n"
                                        + "1- View Holiday requests.\n"
                                        + "2- Accept the holiday.\n"
                                        + "3- Rejected the holiday.\n"
                                        + "4- Exit.");
                                switch (number) {
                                    case 1:
                                        Holiday.viewHolidaies();
                                        break;
                                    case 2:
                                        System.out.println(">>>>> Accept the holiday <<<<<<");
                                        int acceptID = enterNumber("Enter id:");
                                        Holiday.acceptHoliday(acceptID);
                                        break;
                                    case 3:
                                        System.out.println(">>>>> Rejected the holiday <<<<<<");
                                        int rejectID = enterNumber("Enter id:");
                                        Holiday.rejectHoliday(rejectID);
                                        break;
                                    case 4:
                                        adminMenu(id, password);
                                        break;
                                    default:
                                        System.out.println("Enter a valid Number !!");
                                }
                            } while (repeat);
                            break;
                        case 8:
                            do {
                                int number = enterNumber(">>>>> Deactivate & Activate Manager <<<<<\n"
                                        + "1- Activate.\n"
                                        + "2- Deactivate.\n"
                                        + "3- Exit.");
                                switch (number) {
                                    case 1:
                                        System.out.println(">>>>> Activate Manager <<<<<");
//                                        complete from here
                                        int activateID = enterNumber("Enter id:");
                                        ((Admin) obj).activateManager(activateID);
                                        break;
                                    case 2:
                                        int deactivateID = enterNumber(">>>>> Deactivate Manager <<<<<\n"
                                                + "Enter ID:");
                                        ((Admin) obj).deactivateManager(deactivateID);
                                        break;
                                    case 3:
                                        adminMenu(id, password);
                                        break;
                                    default:
                                        System.out.println("Enter a valid number ...");
                                        break;
                                }
                            } while (repeat);
                            break;
                        case 9:
                            Admin.getManagerAndEmployeeCount();
                            adminMenu(id, password);
                            break;
                        case 10:
                            mainMenu();
                            break;

                        default:
                            System.out.println("Enter a valid Number!!\n");
                            adminMenu(id, password);
                    }
                }
            }
        }
        System.out.println("Didn't find the account!!");
        mainMenu();
    }

    public void managerMenu(int id, String password) throws IOException {
        for (Object obj : arr) {
            if (obj instanceof Manager) {
                if (id == ((Manager) obj).getId() && password.equals(((Manager) obj).getPassword())) {
                    if (((Manager) obj).isStatus()) {
                        login = enterNumber(">>>>> Manager <<<<<\n"
                                + "1- Add Employee.\n"
                                + "2- Update Employee.\n"
                                + "3- Delete Employee.\n"
                                + "4- Search Employee.\n"
                                + "5- Report about Employee.\n"
                                + "6- Report about All Employees.\n"
                                + "7- Deactivates & Activate Employee.\n"
                                + "8- Attendance.\n"
                                + "9- Holiday.\n"
                                + "10- Exit.");
                        switch (login) {
                            case 1:
                                ((Manager) obj).addEmployee();
                                managerMenu(id, password);
                                break;
                            case 2:
                                System.out.println(">>>>> Update Employee <<<<<");
                                int updateID = enterNumber("Enter ID:");
                                System.out.println("New Password:");
                                String newPassword = scan.next();
                                ((Manager) obj).updateEmployee(updateID, newPassword);
                                managerMenu(id, password);
                                break;
                            case 3:
                                System.out.println(">>>>> Delete Employee <<<<<");
                                int deleteID = enterNumber("Enter ID:");
                                ((Manager) obj).deleteEmployee(deleteID);
                                managerMenu(id, password);
                                break;
                            case 4:
                                System.out.println(">>>>> Search about Employee <<<<<");
                                int searchID = enterNumber("Enter ID:");
                                ((Manager) obj).searchAboutEmployee(searchID);
                                managerMenu(id, password);
                                break;
                            case 5:
                                System.out.println(">>>>> Report about employee <<<<<\n"
                                        + "Enter ID or Name:");
                                String reportInput = scan.next();
                                try {
                                    int reportNum = Integer.parseInt(reportInput);
                                    ((Manager) obj).reportAboutEmployee(reportNum);
                                } catch (NumberFormatException e) {
                                    ((Manager) obj).reportAboutEmployee(reportInput);
                                }
                                managerMenu(id, password);
                                break;
                            case 6:
                                ((Manager) obj).reportAboutAllEmployees();
                                managerMenu(id, password);
                                break;
                            case 7:
                                do {
                                    int number = enterNumber(">>>>> Deactivate & Activate Employee <<<<<\n"
                                            + "1- Activate.\n"
                                            + "2- Deactivate.\n"
                                            + "3- Exit.");
                                    switch (number) {
                                        case 1:
                                            System.out.println(">>>>> Activate Employee <<<<<");
                                            int activateID = enterNumber("Enter ID:");
                                            ((Manager) obj).activateEmployee(activateID);
                                            break;
                                        case 2:
                                            System.out.println(">>>>> Deactivate Employee <<<<<");
                                            int deactivateID = enterNumber("Enter ID:");
                                            ((Manager) obj).deactivateEmployee(deactivateID);
                                            break;
                                        case 3:
                                            managerMenu(id, password);
                                            break;
                                        default:
                                            System.out.println("Enter a valid number ...");
                                            break;
                                    }
                                } while (repeat);
                                break;
                            case 8:
                                do {
                                    int number = enterNumber(">>>>> Attendance <<<<<<\n"
                                            + "1- Time of attendance.\n"
                                            + "2- Time to Leave.\n"
                                            + "3- Exit.");
                                    switch (number) {
                                        case 1:
                                            ((Manager) obj).attendance();
                                            break;
                                        case 2:
                                            ((Manager) obj).leave();
                                            break;
                                        case 3:
                                            managerMenu(id, password);
                                            break;
                                        default:
                                            System.out.println("Enter a valid number!!");
                                            break;
                                    }
                                } while (repeat);
                                break;
                            case 9:
                                do {
                                    int number = enterNumber(">>>>> Holiday <<<<<\n"
                                            + "1- MyHoliday.\n"
                                            + "2- Creat Holiday.\n"
                                            + "3- Exit.");
                                    switch (number) {
                                        case 1:
                                            Holiday.myHoliday(((Manager) obj).getId());
                                            break;
                                        case 2:
                                            Holiday.creatHoliday(((Manager) obj).getId());
                                            break;
                                        case 3:
                                            managerMenu(id, password);
                                            break;
                                        default:
                                            System.out.println("Enter a valid number ...");
                                            break;
                                    }
                                } while (repeat);
                                break;
                            case 10:
                                mainMenu();
                                break;

                            default:
                                System.out.println("Enter a valid Number!!\n");
                                managerMenu(id, password);
                        }
                    } else {
                        System.out.println("You are not activated yet !!");
                        mainMenu();
                    }
                }
            }
        }
        System.out.println("Didn't find the account!!");
        mainMenu();
    }

    public void employeeMenu(int id, String password) throws IOException {
        for (Object obj : arr) {
            if (obj instanceof Employee) {
                if (id == ((Employee) obj).getId() && password.equals(((Employee) obj).getPassword())) {
                    if (((Employee) obj).isStatus()) {
                        login = enterNumber(">>>>> Employee <<<<<\n"
                                + "1- Change Password.\n"
                                + "2- Attendance.\n"
                                + "3- Holiday.\n"
                                + "4- Exit.");
                        switch (login) {
                            case 1:
                                ((Employee) obj).changePassword();
                                employeeMenu(id, ((Employee) obj).getPassword());
                                break;
                            case 2:
                                do {
                                    int number = enterNumber(">>>>> Attendance <<<<<<\n"
                                            + "1- Time of attendance.\n"
                                            + "2- Time to Leave.\n"
                                            + "3- Exit.");
                                    switch (number) {
                                        case 1:
                                            ((Employee) obj).attendance();
                                            break;
                                        case 2:
                                            ((Employee) obj).leave();
                                            break;
                                        case 3:
                                            employeeMenu(id, ((Employee) obj).getPassword());
                                            break;
                                        default:
                                            System.out.println("Enter a valid number!!");
                                            break;
                                    }
                                } while (repeat);
                                break;
                            case 3:
                                do {
                                    int number = enterNumber(">>>>> Holiday <<<<<\n"
                                            + "1- MyHoliday.\n"
                                            + "2- Creat Holiday.\n"
                                            + "3- Exit.");
                                    switch (number) {
                                        case 1:
                                            Holiday.myHoliday(((Employee) obj).getId());
                                            break;
                                        case 2:
                                            Holiday.creatHoliday(((Employee) obj).getId());
                                            break;
                                        case 3:
                                            employeeMenu(id, ((Employee) obj).getPassword());
                                            break;
                                        default:
                                            System.out.println("Enter a valid number ...");
                                            break;
                                    }
                                } while (repeat);
                                break;
                            case 4:
                                mainMenu();
                                break;
                            default:
                                System.out.println("Enter a valid Number!!\n");
                                employeeMenu(id, ((Employee) obj).getPassword());
                        }
                    } else {
                        System.out.println("You are not activated yet !!");
                        mainMenu();
                    }
                }
            }
        }
        System.out.println("Didn't find the account!!");
        mainMenu();
    }

    public void aboutMenu() throws IOException {
        System.out.println(">>>>> About Menu <<<<<");
        System.out.println("** Comapny Attendance Management System **\n");
        mainMenu();
    }

    public static void main(String[] args) throws EOFException, IOException, ClassNotFoundException {

        File usersFile = new File("usersFile.txt");
        File holidies = new File("holidies.txt");
        usersFile.createNewFile();
        holidies.createNewFile();
        FileInputStream fisToUsersFile = new FileInputStream(usersFile);
        FileInputStream fisToHolidies = new FileInputStream(holidies);
        ObjectInputStream oisToUsersFile = new ObjectInputStream(fisToUsersFile);
        ObjectInputStream oisToHolidies = new ObjectInputStream(fisToHolidies);
        if (fisToUsersFile.available() > 0) {
            arr = (ArrayList<Object>) oisToUsersFile.readObject();
        }
        if (fisToHolidies.available() > 0) {
            Holiday.holidaies = (ArrayList<Holiday>) oisToHolidies.readObject();
        }
        oisToHolidies.close();
        oisToUsersFile.close();
        fisToUsersFile.close();
        fisToHolidies.close();

        Admin admin = new Admin(120221624, "1");
        if (!(arr.contains(admin))) {
            Menu.arr.add(admin);
        }
        Menu menu = new Menu();
        menu.mainMenu();

    }
}
