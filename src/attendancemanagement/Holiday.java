package attendancemanagement;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Scanner;

public class Holiday implements Serializable {

    private int id;
    private String name;
    private String reason;
    private String details;
    private String date;
    private int check = 0;
    static ArrayList<Holiday> holidaies = new ArrayList<>();
    Scanner scan = new Scanner(System.in);

    public Holiday(int id, String name, String reason, String details, String date) {
        this.id = id;
        this.name = name;
        this.reason = reason;
        this.details = details;
        this.date = date;
    }

    public static void creatHoliday(int id) {
        Scanner scan = new Scanner(System.in);
        System.out.println(">>>>> Creat Holiday <<<<<");
        String name = "user";
        for (Object obj : (ArrayList<User>) User.arr) {
            User user = (User) obj;
            if (id == user.getId()) {
                if (user instanceof Manager) {
                    Manager manager = (Manager) user;
                    name = manager.getName();
                } else if (user instanceof Employee) {
                    Employee employee = (Employee) user;
                    name = employee.getName();

                }
            }
        }
        System.out.println("Enter Reason :");
        String reason = scan.next();
        System.out.println("Enter Details :");
        String details = scan.next();
        System.out.println("Enter Date :");
        String date = scan.next();
        Holiday holiday = new Holiday(id, name, reason, details, date);
        holidaies.add(holiday);
        System.out.println("Holiday has succcessfuly created 😊");

    }

    public static void myHoliday(int id) {
        System.out.println(">>>>> My Holiday <<<<<");
        for (Holiday holiday : holidaies) {
            if (((Holiday) holiday).id == id) {
                System.out.println("ID: " + holiday.id + " || Name: " + holiday.name + " || Reason: " + holiday.reason
                        + " || Details: " + holiday.details + " || date: " + holiday.date + " || check: " + holiday.check);
            }
        }
        System.out.println("");
    }

    public static void viewHolidaies() {
        System.out.println(">>>>> Holidays <<<<<");
        for (Holiday holiday : holidaies) {
            System.out.println("ID: " + holiday.id + " || Name: " + holiday.name + " || Reason: " + holiday.reason
                    + " || Details: " + holiday.details + " || date: " + holiday.date);
        }
//        System.out.println("");
    }

    public static void acceptHoliday(int id) {
        boolean isFound = false;
        for (Holiday holiday : holidaies) {
            if (id == holiday.id) {
                if (holiday.check == 0) {
//              ((Holiday) holiday).check = 1;
                    holiday.check = 1;
                    System.out.println("Approved successfully ..");
                    isFound = true;
                    break;
                }
            }
        }
        if (!isFound) {
            System.out.println("Can't find the Holiday!!");
        }
    }

    public static void rejectHoliday(int id) {
        boolean isFound = false;
        for (Holiday holiday : holidaies) {
            if (id == holiday.id) {
                if (holiday.check == 0) {
//                  ((Holiday) holiday).check = 2;
                    holiday.check = 2;
                    System.out.println("The request was rejected.");
                    isFound = true;
                    break;
                }
            }
        }
        if (!isFound) {
            System.out.println("Can't find the Holiday!!");
        }
    }

    // new
    public static void deleteHolidaies(int id) {
        ArrayList<Holiday> remove = new ArrayList<>();
        for (Holiday h : holidaies) {
            if (h.id == id) {
                remove.add(h);
            }
        }
        holidaies.removeAll(remove);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public int getCheck() {
        return check;
    }

    public void setCheck(int check) {
        this.check = check;
    }

    public static ArrayList<Holiday> getHolidaies() {
        return holidaies;
    }

    public static void setHolidaies(ArrayList<Holiday> holidaies) {
        Holiday.holidaies = holidaies;
    }

    public Scanner getScan() {
        return scan;
    }

    public void setScan(Scanner scan) {
        this.scan = scan;
    }

}
