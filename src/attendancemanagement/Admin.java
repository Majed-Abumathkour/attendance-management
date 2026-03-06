package attendancemanagement;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.InputMismatchException;

public class Admin extends User {

    public Admin(int id, String password) {
        super(id, password);
    }

    public void addManager() {
        System.out.println(">>>>> Add Manager <<<<<<");
        boolean isDuplicateId;
        int id;
        do {/*refuse the id if there is another id equals it*/
            isDuplicateId = false;
            id = Menu.enterId();
            for (Object obj : arr) {
                User user = (User) obj;
                if (id == user.getId()) {
                    System.out.println("This ID already exists.");
                    isDuplicateId = true;
                    break;
                }
            }
        } while (isDuplicateId);
        System.out.println("Enter name :");
        String name = scan.next();
        System.out.println("Enter password :");
        String password = scan.next();
        System.out.println("Enter email :");
        String email = scan.next();
        System.out.println("Enter phone number :");
        String phoneNum = Menu.truePhoneNumber(scan.next());
        int stat = Menu.enterNumber("Enter Status:");
        while (!(stat == 0 || stat == 1)) {
            System.out.println("Enter 0 for deactivated, or 1 for activated.😇");
            stat = Menu.enterNumber("Enter Status:");
        }
        boolean status = false;
        if (stat == 1) {
            status = true;
        }
        Manager obj = new Manager(id, password, name, email, phoneNum, status);
        arr.add(obj);
        System.out.println("The Manager has been successfully added ...");
    }

    public void deactivateManager(int id) {
        Manager manager = Manager.searchManager(id);
        if (manager != null) {
            if (manager.isStatus()) {
                Manager.searchManager(id).setStatus(false);
                System.out.println("The account has been disabled.");
            } else {
                System.out.println("the status is already set to 0.");
            }
        } else {
            System.out.println("Can't find the account.");
        }
    }

    public void activateManager(int id) {
        Manager manager = Manager.searchManager(id);
        if (manager != null) {
            if (!(manager.isStatus())) {
                Manager.searchManager(id).setStatus(true);
                System.out.println("The account has been activated.");
            } else {
                System.out.println("the status is already set to 1.");
            }
        } else {
            System.out.println("Can't find the account!!");

        }
    }

    public void reportAboutAllManagers() {
        int num = Menu.enterNumber(">>>>> Choose the view of the data on the screen <<<<<\n"
                + "1- Ascending order by name.\n"
                + "2- Decreceing order by name.");
        ArrayList<Manager> managers = new ArrayList<>();
        for (int i = 0; i < arr.size(); i++) {
            if (arr.get(i) instanceof Manager) {
                managers.add((Manager) arr.get(i));
            }
        }

        if (num == 1) {
            managers.sort(Comparator.comparing(Manager::getName));
        } else if (num == 2) {
            managers.sort(Comparator.comparing(Manager::getName).reversed());
        } else {
            System.out.println("Enter a valid Number ..");
            reportAboutAllManagers();
        }
        for (Manager manager : managers) {
            System.out.println("Id: " + manager.getId()
                    + " || Name: " + manager.getName()
                    + " || Password: " + manager.getPassword()
                    + " || Phone number: " + manager.getPhoneNum()
                    + " || Email: " + manager.getEmail()
                    + " || status: " + (manager.isStatus() ? "1" : "0"));
        }
    }

    public void reportAboutManager(int id) {
        if (Manager.searchManager(id) == null) {
            System.out.println("Can't find the account!!");
        } else {
            Manager manager = Manager.searchManager(id);
            System.out.println("Id: " + manager.getId()
                    + " || Name: " + manager.getName()
                    + " || Password: " + manager.getPassword()
                    + " || Phone number: " + manager.getPhoneNum()
                    + " || Email: " + manager.getEmail()
                    + " || status: " + (manager.isStatus() ? "1" : "0"));
        }
    }

    public void reportAboutManager(String name) {
        boolean foundManager = false;
        for (Object obj : arr) {
            if (obj instanceof Manager && name.equals(((Manager) obj).getName())) {
                Manager manager = (Manager) obj;
                System.out.println("Id: " + manager.getId()
                        + " || Name: " + manager.getName()
                        + " || Password: " + manager.getPassword()
                        + " || Phone number: " + manager.getPhoneNum()
                        + " || Email: " + manager.getEmail()
                        + " || status: " + (manager.isStatus() ? "1" : "0"));
                foundManager = true;
                break;
            }
        }
        if (!foundManager) {
            System.out.println("Can't find the account!!");
        }
    }

    public void searchAboutManager(int id) {
        System.out.println(">>>>> Search about Manager <<<<<");
        Manager manager = Manager.searchManager(id);
        if (manager != null) {
            System.out.println(manager.getName() + " || " + (manager.isStatus() ? "1" : "0"));
        } else {
            System.out.println("Can't find the account !!");
        }
    }

    public void deleteManager(int id) {
        System.out.println(">>>>> Delete Manager <<<<<");
        Manager manager = Manager.searchManager(id);
        if (manager == null) {
            System.out.println("Can't find the account!");
        } else {
            arr.remove(manager);
            Holiday.deleteHolidaies(id);
            System.out.println("The manager was successfully deleted.");
        }

    }

    public void updateManager(int id, String newPassword) {
        Manager manager = Manager.searchManager(id);
        if (Manager.searchManager(id) == null) {
            System.out.println("can't find the account!\n");
        } else {
            if (newPassword.equals(manager.getPassword())) {
                System.out.println("it's the same password.\n");
            } else {
                manager.setPassword(newPassword);
                System.out.println("The manager password was successfully updated.\n");
            }
        }
    }

    public static void getManagerAndEmployeeCount() {
        int countOfManagers = 0;
        int countOfEmployees = 0;
        for (int i = 0; i < arr.size(); i++) {
            if (arr.get(i) instanceof Manager) {
                countOfManagers++;
            } else if (arr.get(i) instanceof Employee) {
                countOfEmployees++;
            }
        }
        System.out.println("- Manager Count: " + countOfManagers + "\n"
                + "- Employee Count: " + countOfEmployees);
    }

}
