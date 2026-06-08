package ra.entity;

import java.util.Scanner;

public class Employee {
    private String employeeId;
    private String employeeName;
    private Role role; // ?
    private double salary;

    public enum Role {
        DEV, TESTER, PM, BA
    }

    // Constructor
    public Employee(){}

    public Employee(String employeeId, String employeeName, Role role, double salary){
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.role = role;
        this.salary = salary;
    }

    // Getters và Setters
    public String getEmployeeId(){ return employeeId; }
    public void setEmployeeId(String employeeId){ this.employeeId = employeeId; }

    public String getEmployeeName(){ return employeeName; }
    public void setEmployeeName(String employeeName) { this.employeeName = employeeName; }

    public Role getRole(){ return role;}
    public void setRole(Role role) { this.role = role;}

    public double getSalary() { return salary; }
    public void setSalary(double salary) {
        if (salary > 0){
            this.salary = salary;
        } else {
            System.err.println("Lỗi: Lương phải > 0!");
        }
    }


    public void inputData(Scanner scanner, Employee[] arrEmp, int index){
        // Nhập mã bắt đầu E + 4 số
        while (true){
            System.out.print("Mã nhân viên (E + 4 số, VD: E0001): ");
            String id = scanner.nextLine().trim(); //?
            if (id.matches("E\\d{4}")){
                boolean exist = false;
                for (int i = 0; i < index; i++){
                    if (arrEmp[i].getEmployeeId().equals(id)){
                        exist = true;
                        break;
                    }
                }

                if (!exist){
                    employeeId = id;
                    break;
                } else {
                    System.out.println("Mã đã tồn tại!");
                }
            } else {
                System.out.println("Mã không hợp lệ!");
            }
        }

        // nhập tên (6-30 kí tự)
        while (true){
            System.out.print("Tên nhân viên (6-30 kí tự): ");
            String name = scanner.nextLine();
            if (name.length() >= 6 && name.length() <= 30){
                employeeName = name;
                break;
            } else {
                System.out.println("Tên không hợp lệ!");
            }
        }

        //Nhập role
        while (true){
            System.out.print("Vai trò (DEV, TESTER, PM ,BA): ");
            try {
                role = Role.valueOf(scanner.nextLine().trim().toUpperCase());
                break;
            } catch (IllegalArgumentException a) {
                System.out.println("Role không hợp lệ!");
            }
        }

        // Nhập lương (>0)
        while (true){
            System.out.print("Lương: ");
            try {
                double s = Double.parseDouble(scanner.nextLine());
                if (s > 0){
                    salary = s;
                    break;
                }
                System.out.println("Lương phải > 0!");
            } catch (NumberFormatException e) {
                System.out.println("Nhập số!");
            }
        }

    }

    public void displayData(){
        System.out.printf("Mã: %s | Họ tên: %s | Vai trò: %s | Lương: %.2f%n", employeeId, employeeName, role, salary);
    }



}
