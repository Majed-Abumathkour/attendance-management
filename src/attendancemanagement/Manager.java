package attendancemanagement;

public class Manager extends User {

    private String name;
    private String email;
    private String phoneNum;
    private boolean status;
    private String checkIn;
    private String checkOut;

    public Manager(int id, String password, String name, String email, String phoneNum, boolean status) {
        super(id, password);
        this.name = name;
        this.email = email;
        this.phoneNum = phoneNum;
        this.status = status;
    }

    public void addEmployee() {
        System.out.println(">>>>> Add Employee <<<<<<");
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
        int empType = Menu.enterNumber("Types of employees (1) <Full-time> or (2) <Part-time> :");
        while (!(empType == 1 || empType == 2)) {
            System.out.println("Enter 1 for full-time, or 2 for part-time only.😇");
            empType = Menu.enterNumber("The type: ");
        }
        int stat = Menu.enterNumber("Enter Status : ");
        while (!(stat == 0 || stat == 1)) {
            System.out.println("Enter 0 for deactivated, or 1 for activated only.😇");
            stat = Menu.enterNumber("Enter Status:");
        }
        boolean status = false;
        if (stat == 1) {
            status = true;
        }
        Employee emp = new Employee(id, password, name, email, phoneNum, status, empType);
        arr.add(emp);
        System.out.println(" The Employee has been successfully added ...");
    }

    public void deactivateEmployee(int id) {
        Employee employee = Employee.searchEmployee(id);
        if (employee != null) {
            if (employee.isStatus()) {
                Employee.searchEmployee(id).setStatus(false);
                System.out.println("The account has been deactivated.");
            } else {
                System.out.println("the status is already set to 0");
            }
        } else {
            System.out.println("Can't find the account.");
        }
    }

    public void activateEmployee(int id) {
        Employee employee = Employee.searchEmployee(id);
        if (employee != null) {
            if (!(employee.isStatus())) {
                Employee.searchEmployee(id).setStatus(true);
                System.out.println("The account has been activated.");
            } else {
                System.out.println("the status is already set to 1");
            }
        } else {
            System.out.println("Can't find the account.");

        }
    }

    public void reportAboutAllEmployees() {
        for (int i = 0; i < arr.size(); i++) {
            if (arr.get(i) instanceof Employee) {
                Employee employee = (Employee) arr.get(i);
                System.out.println("Id: " + employee.getId()
                        + " || Name: " + employee.getName()
                        + " || Password: " + employee.getPassword()
                        + " || Phone number: " + employee.getPhoneNum()
                        + " || Email: " + employee.getEmail()
                        + " || status: " + (employee.isStatus() ? "1" : "0"));
            }
        }
        System.out.println("");
    }

    public void reportAboutEmployee(int id) {
        if (Employee.searchEmployee(id) == null) {
            System.out.println("Can't find the account!!");
        } else {
            Employee employee = Employee.searchEmployee(id);
            System.out.println("Id: " + employee.getId()
                    + " || Name: " + employee.getName()
                    + " || Password: " + employee.getPassword()
                    + " || Phone number: " + employee.getPhoneNum()
                    + " || Email: " + employee.getEmail()
                    + " || status: " + (employee.isStatus() ? "1" : "0"));
        }
    }

// public static Employee
    public void reportAboutEmployee(String name) {
        boolean foundEmployee = false;
        for (Object obj : arr) {
            if (obj instanceof Employee && name.equals(((Employee) obj).getName())) {
                Employee employee = (Employee) obj;
                System.out.println("Id: " + employee.getId()
                        + " || Name: " + employee.getName()
                        + " || Password: " + employee.getPassword()
                        + " || Phone number: " + employee.getPhoneNum()
                        + " || Email: " + employee.getEmail()
                        + " || status: " + (employee.isStatus() ? "1" : "0"));
                foundEmployee = true;
                break;
            }
        }
        if (!foundEmployee) {
            System.out.println("Can't find the account!!");
        }
    }

    public void searchAboutEmployee(int id) {
        Employee employee = Employee.searchEmployee(id);
        if (employee != null) {
            System.out.println(employee.getName() + " || " + (employee.isStatus() ? "1" : "0"));
        } else {
            System.out.println("Can't find the account !!");
        }
    }

    public void deleteEmployee(int id) {
        if (Employee.searchEmployee(id) == null) {
            System.out.println("can't find the account!");
        } else {
            arr.remove(Employee.searchEmployee(id));
            Holiday.deleteHolidaies(id);
            System.out.println("The Employee has been successfully deleted. 😒");
        }
    }

    public void updateEmployee(int id, String newPassword) {
        Employee employee = Employee.searchEmployee(id);
        if (Employee.searchEmployee(id) == null) {
            System.out.println("can't find the account!\n");
        } else {
            if (newPassword.equals(employee.getPassword())) {
                System.out.println("it's the same password.\n");
            } else {
                employee.setPassword(newPassword);
                System.out.println("The Employee data was successfully updated. 😊\n");
            }
        }
    }

    public void attendance() {
        System.out.println(">>>>> Time of attendance <<<<<\n"
                + "Enter the time.");
        String time = scan.next();
        checkIn = time;
    }

    public void leave() {
        System.out.println(">>>>> Time to leave <<<<<\n"
                + "Enter the time.");
        String time = scan.next();
        checkOut = time;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNum() {
        return phoneNum;
    }

    public void setPhoneNum(String phoneNum) {
        this.phoneNum = phoneNum;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public String getCheckIn() {
        return checkIn;
    }

    public void setCheckIn(String checkIn) {
        this.checkIn = checkIn;
    }

    public String getCheckOut() {
        return checkOut;
    }

    public void setCheckOut(String checkOut) {
        this.checkOut = checkOut;
    }
}
