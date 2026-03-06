package attendancemanagement;
//import attendancemanagement.Admin;
//import attendancemanagement.Admin;
//import attendancemanagement.Employee;
//import attendancemanagement.Employee;
//import attendancemanagement.Manager;
//import attendancemanagement.Manager;
import java.io.Serializable;
import java.util.Scanner;
import java.util.ArrayList;

public class User implements Serializable {
    static Scanner scan = new Scanner(System.in);
    private int id;
    private String password;
    static ArrayList arr = new ArrayList();

    public static ArrayList getArr() {
        return arr;
    }

    public static void setArr(ArrayList arr) {
        User.arr = arr;
    }
    
    
    public User(int id, String password){
    this.id = id;
    this.password = password;
    }

    public User() {
        
    }
    
    public static Admin searchAdmin(int id){
        for (Object obj : arr) {
            if (obj instanceof Admin && id == ((Admin)obj).getId()) {
                return (Admin)obj;
            }
        }
        return null;
    }
    
    public static Manager searchManager(int id){
        for (Object obj : arr) {
            if (obj instanceof Manager && id == ((Manager)obj).getId()) {
                return (Manager)obj;
            }
        }
        return null;
    }
    
    public static Employee searchEmployee(int id){
        for (Object obj : arr) {
            if (obj instanceof Employee && id == ((Employee)obj).getId()) {
                return (Employee)obj;
            }
        }
        return null;
    }
    
   
    
    public int getId() {
        return id;
    }
    

    public void setId(int id) {
        this.id = id;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
