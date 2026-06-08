package ra.entity;

import java.util.Scanner;
import java.time.format.DateTimeFormatter;
import java.time.LocalDate;


public class Project {

    private String projectId;
    private String projectName;
    private LocalDate startDate;
    private LocalDate endDate;
    private Employee[] employees;
    private int employeeCount;
    private Status status;

    public enum Status {
        PLANNING, RUNNING, FINISHED
    }

    public Project() {
        employees = new Employee[100];
        employeeCount = 0;
    }

    public Project(String projectId, String projectName, LocalDate startDate, LocalDate endDate) {
        this();
        this.projectId = projectId;
        this.projectName = projectName;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public String getProjectId() {
        return projectId;
    }
    public void setProjectId(String projectId) {
        this.projectId = projectId;
    }

    public String getProjectName() {
        return projectName;
    }
    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public LocalDate getStartDate() {
        return startDate;
    }
    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }
    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public Employee[] getEmployees(){
        return employees;
    }
    public int getEmployeeCount(){
        return employeeCount;
    }

    public Status getStatus(){
        return status;
    }
    public void setStatus(Status status){
        this.status = status;
    }


    // Thêm nhân viên
    public boolean addEmployee(Employee emp) {
        if (employeeCount < employees.length) {
            employees[employeeCount++] = emp;
            return true;
        }
        return false;
    }

    // Nhập dữ liệu
    public void inputData(Scanner scanner, Project[] arrProject, int index, Employee[] arrEmp, int empCount) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        // Nhập projectId
        while (true) {
            System.out.print("Mã dự án (P + 4 số): ");
            String id = scanner.nextLine();
            if (id.matches("P\\d{4}")) {
                boolean exist = false;
                for (int i = 0; i < index; i++) {
                    if (arrProject[i].getProjectId().equals(id)) {
                        exist = true;
                        break;
                    }
                }

                if (!exist) {
                    projectId = id;
                    break;
                } else {
                    System.out.println("Mã đã tồn tại!");
                }

            } else {
                System.out.println("Mã không hợp lệ");
            }
        }

        // Nhập projectName
        while (true) {
            System.out.print("Tên dự án: ");
            String name = scanner.nextLine().trim();
            if (name.length() >= 10 && name.length() <= 50) {
                boolean exist = false;
                for (int i = 0; i < index; i++) {
                    if (arrProject[i].projectName.equalsIgnoreCase(name)) {
                        exist = true;
                        break;
                    }
                }

                if (!exist) {
                    projectName = name;
                    break;
                } else {
                    System.out.println("Lỗi: Tên đã tồn tại");
                }
            } else {
                System.out.println("Lỗi: Tên phải 10 đến 50 kí tự!");
            }
        }

        // Nhập startDate
        while (true) {
            System.out.print("Ngày bắt đầu (dd/MM/yyyy): ");
            try {
                startDate = LocalDate.parse(scanner.nextLine().trim(), formatter);
                break;
            } catch (Exception e) {
                System.out.println("Lỗi: Sai định dạng!");
            }
        }

        // Nhập endDate
        while (true) {
            System.out.print("Ngày kết thúc (dd/MM/yyyy): ");
            try {
                endDate = LocalDate.parse(scanner.nextLine(), formatter);
                break;
            } catch (Exception e) {
                System.out.println("Lỗi: Sai định dạng!");
            }
        }

        // Nhập status
        while (true) {
            System.out.print("Trạng thái (PLANNING, RUNNING, FINISHED): ");
            try {
                status = Status.valueOf(scanner.nextLine().trim().toUpperCase());
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("Trạng thái không hợp lệ!");
            }
        }

        // Thêm nhân viên
        System.out.println("Danh sách nhân viên có thể thêm: ");
        for (int i = 0; i < empCount; i++) {
            arrEmp[i].displayData();
        }
        System.out.print("Số lượng nhân viên tham gia: ");
        int n = Integer.parseInt(scanner.nextLine());
        for (int i = 0; i < n; i++) {
            System.out.print("Thêm ID nhân viên thứ " + (i + 1) + ": ");
            String empId = scanner.nextLine().trim();
            boolean found = false;
            for (int j = 0; i < empCount; i++) {
                if (arrEmp[i].getEmployeeId().equals(empId)) {
                    addEmployee(arrEmp[i]);
                    found = true;
                    break;
                }
            }
            if (!found) {
                System.out.println("Không tìm thấy nhân viên, bỏ qua! Vui lòng nhập đủ họ tên.");
            }
        }
    }

    public void displayData(){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.printf("Mã: %s | Tên: %s | %s -> %s | Status: %s%n", projectId, projectName, startDate.format(formatter), endDate.format(formatter), status);
        System.out.println("Nhân viên tham gia: ");
        if (employeeCount == 0) {
            System.out.println("Không có ");
        }
        else {
            for (int i = 0; i < employeeCount; i++){
                System.out.print(" ");
                employees[i].displayData();
            }
        }
    }

}

