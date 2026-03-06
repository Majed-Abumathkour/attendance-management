package attendancemanagement;

public class Employee extends User {

    private String name;
    private String email;
    private String phoneNum;
    private boolean isStatus;
    private int empType;
    private String checkIn;
    private String checkOut;

    public Employee(int id, String password, String name, String email, String phoneNum, boolean isStatus, int empType) {
        super(id, password);
        this.name = name;
        this.email = email;
        this.phoneNum = phoneNum;
        this.isStatus = isStatus;
        this.empType = empType;
    }

    public void changePassword() {
        System.out.println(">>>>> Change Password <<<<<<\n"
                + "Enter new Password :");
        String newPassword = scan.next();
        if (newPassword.equals(this.getPassword())) {
            System.out.println("it's the same password.");
        } else {
            this.setPassword(newPassword);
            System.out.println("The password change sucessfuly.");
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

    public int getEmpType() {
        return empType;
    }

    public void setEmpType(int empType) {
        this.empType = empType;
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
        return isStatus;
    }

    public void setStatus(boolean status) {
        this.isStatus = status;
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
