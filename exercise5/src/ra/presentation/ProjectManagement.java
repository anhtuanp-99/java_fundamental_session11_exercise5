package ra.presentation;

import ra.entity.Employee;
import ra.entity.Project;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class ProjectManagement {

    private static final Scanner scanner = new Scanner(System.in);
    private static Employee[] employees = new Employee[100];
    private static int empCount = 0;
    private static Project[] projects = new Project[100];
    private static int projCount = 0;

    public static void main(String[] args) {

        int choice;
        do {
            printMenu();
            choice = readIn("Lựa chọn của bạn: ", 3);
            switch (choice){
                case 1 -> employeeManagement();
                case 2 -> projectManagement();
                case 3 -> System.out.println("Thoát.");
            }
        } while (choice != 3);
    }

    private static void printMenu(){
        System.out.println("\n============ QUẢN LÍ DỰ ÁN ============");
        System.out.println("1. Quản lí nhân viên");
        System.out.println("2. Quản lí dự án");
        System.out.println("3. Thoát");
        System.out.println("=======================================");
    }




    private static void employeeManagement(){
        int choice;
        do {
            employeeManagementMenu();
            choice = readIn("Lựa chọn của bạn: ", 7);
            switch (choice){
                case 1 -> addEmployee();
                case 2 -> displayEmployee();
                case 3 -> updateEmployee();
                case 4 -> deleteEmployee();
                case 5 -> searchEmployeeByName();
                case 6 -> sortEmployeeBySalary();
                case 7 -> System.out.println("Thoát.");
            }
        } while (choice != 7);
    }

    private static void employeeManagementMenu(){
        System.out.println("\n============ QUẢN LÍ NHÂN VIÊN =============");
        System.out.println("1. Thêm nhân viên");
        System.out.println("2. Hiển thị danh sách nhân viên");
        System.out.println("3. Cập nhật thông tin nhân viên");
        System.out.println("4. Xóa nhân viên");
        System.out.println("5. Tìm kiếm nhân viên theo tên");
        System.out.println("6. Sắp xếp nhân viên theo lương giảm dần");
        System.out.println("7. Thoát");
        System.out.println("============================================");
    }

    // -----------------------------------------------------------------------------------------------
    private static void projectManagement(){
        int choice;
        do {
            projectManagementMenu();
            choice = readIn("Lựa chọn của bạn: ", 9);
            switch (choice){
                case 1 -> addProject();
                case 2 -> displayProject();
                case 3 -> updateProject();
                case 4 -> deleteProject();
                case 5 -> addEmployeeToProject();
                case 6 -> searchProjectByName();
                case 7 -> statisticRoleProjectByName();
                case 8 -> findRunningProjectNearestFinish();
                case 9 -> System.out.println("Thoát quản lí dự án.");
            }
        } while (choice != 9);
    }

    private static void projectManagementMenu(){
        System.out.println("\n================== QUẢN LÍ DỰ ÁN =================");
        System.out.println("1. Thêm dự án");
        System.out.println("2. Hiển thị danh sách dự án");
        System.out.println("3. Cập nhật thông tin dự án");
        System.out.println("4. Xóa dự án (chỉ khi chưa có nhân viên tham gia");
        System.out.println("5. Thêm nhân viên vào dự án");
        System.out.println("6. Tìm dự án theo tên");
        System.out.println("7. Thống kê số lượng nhân viên theo vai trò trong từng dự án");
        System.out.println("8. Tìm dự án đang chạy và gần kết thúc nhất");
        System.out.println("9. Thoát");
        System.out.println("==================================================");
    }

    private static int readIn(String prompt, int max){
        while (true){
            System.out.print(prompt);
            try {
                int n = Integer.parseInt(scanner.nextLine());
                if (n >= 1 && n <= max){
                    return n;
                } else {
                    System.out.printf("Vui lòng nhập từ 1 đến %d: ", max);
                }
            } catch (NumberFormatException a){
                System.out.println("Nhập số!");
            }
        }
    }

    // ==================== NHÂN VIÊN ====================
    private static void addEmployee(){
        if (empCount > employees.length){
            System.out.println("Đã đầy!");
        } else {
            Employee e = new Employee();
            e.inputData(scanner, employees, empCount);
            employees[empCount++] = e;
            System.out.println("Thêm thành công!");
        }
    }

    private static void displayEmployee(){
        if (empCount == 0) {
            System.out.println("Chưa có nhân viên!");
        } else {
            for (int i = 0; i < empCount; i++){
                employees[i].displayData();
            }
        }
    }

    private static void updateEmployee(){
        System.out.print("Nhập mã nhân viên cần sửa: ");
        String id = scanner.nextLine();
        for (int i = 0; i < empCount; i++){
            if (employees[i].getEmployeeId().equals(id)){
                System.out.println("Nhập thông tin mới (bỏ trống giữ nguyên):");
                System.out.print("Tên mới: ");
                String newName = scanner.nextLine();
                if (!newName.isEmpty()) employees[i].setEmployeeName(newName);
                System.out.print("Vai trò mới (DEV, TESTER, BA, PM): ");
                String roleStr = scanner.nextLine();
                if (!roleStr.isEmpty()) {
                    try {
                        employees[i].setRole(Employee.Role.valueOf(roleStr.toUpperCase()));
                    } catch (Exception e){}
                }
                System.out.print("Lương mới: ");
                String salaryStr = scanner.nextLine();
                try {
                    employees[i].setSalary(Double.parseDouble(salaryStr));
                } catch (Exception e){
                    System.out.println("Lỗi: Lương phải là một số!");
                }
                System.out.println("Cập nhật thành công!");
                return;
            }
        }
        System.out.println("Không tìm thấy nhân viên này!");
    }

    private static void deleteEmployee(){
        System.out.print("Nhập mã nhân viên cần xóa: ");
        String id = scanner.nextLine();
        for (int i = 0; i < empCount; i++){
            if (employees[i].getEmployeeId().equals(id)){
                for (int j = i; j < empCount - 1; j++){
                    employees[j] = employees[j + 1];
                }
                employees[--empCount] = null;
                System.out.println("Xóa thành công!");
                return;
            }
        }
        System.out.println("Không tìm thấy mã nhân viên này!");
    }

    private static void searchEmployeeByName(){
        System.out.print("Nhập tên nhân viên cần tìm: ");
        String keyword = scanner.nextLine().toLowerCase();
        boolean found = false;
        for (int i = 0; i < empCount; i++){
            if (employees[i].getEmployeeName().toLowerCase().contains(keyword)){
                employees[i].displayData();
                found = true;
            }
        }
        if (!found){
            System.out.println("Không tìm thấy!");
        }
    }

    private static void sortEmployeeBySalary(){
        for (int i = 0; i < empCount; i++){
            for (int j = 0; j < empCount - i - 1; j++){
                if (employees[j].getSalary() < employees[j + 1].getSalary()){
                    Employee temp = employees[j];
                    employees[j]= employees[j + 1];
                    employees[j + 1] = temp;
                }
            }
        }
        System.out.println("Đã sắp xếp theo lương giảm dần.");
        displayEmployee();
    }


    //======================= DỰ ÁN ==========================
    private static void addProject(){
        if (projCount >= projects.length){
            System.out.println("Đã đầy!");
        } else {
            Project p = new Project();
            p.inputData(scanner, projects, projCount, employees, empCount);
            projects[projCount++] = p;
            System.out.println("Thêm thành công!");
        }
    }

    private static void displayProject(){
        System.out.println("-------- Thông tin dự án --------");
        for (int i = 0; i < projCount; i++){
            if (projCount == 0){
                System.out.println("Chưa có dự án nào!");
            } else {
                projects[i].displayData();
            }
        }
    }

    private static void updateProject(){
        System.out.print("Nhập mã project cần sửa: ");
        String id = scanner.nextLine();
        for (int i = 0; i < projCount; i++){
            if (projects[i].getProjectId().equals(id)){
                System.out.print("Tên dự án mới: ");
                String newName = scanner.nextLine();
                if (!newName.isEmpty()) projects[i].setProjectName(newName);
                System.out.print("Ngày bắt đầu mới (dd/MM/yyyy): ");
                String startStr = scanner.nextLine();
                try {
                    projects[i].setStartDate(LocalDate.parse(startStr, java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")));
                } catch (Exception e) {

                }
                System.out.print("Ngày kết thúc mới (dd/MM/yyyy): ");
                String endStr = scanner.nextLine();
                try {
                    projects[i].setEndDate(LocalDate.parse(endStr, java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")));
                }  catch (Exception e){

                }
                System.out.print("Trạng thái mới: ");
                String statusStr = scanner.nextLine();
                if (!statusStr.isEmpty()){
                    try {
                        projects[i].setStatus(Project.Status.valueOf(statusStr.toUpperCase()));
                    } catch (Exception e){
                        System.out.println("Lỗi: Trạng thái không hợp lệ!");
                    }
                }
                System.out.println("Cập nhật thành công!");
                return; //?
            }
        }
        System.out.println("Không tìm thấy mã nhân viên này!");
    }

    private static void deleteProject(){
        System.out.print("Nhập mã dự án cần xóa: ");
        String id = scanner.nextLine();
        for (int i = 0; i < projCount; i++){
            if (projects[i] != null && projects[i].getProjectId().equals(id)){
                if (projects[i].getEmployeeCount() == 0){
                    for (int j = i; j < projCount - 1; j++){
                        projects[j] = projects[j + 1];
                    }
                    projects[--projCount] = null;
                    System.out.println("Xóa thành công!");
                    return;
                } else {
                    System.out.println("Không thể xóa dự án do đã có nhân viên!");
                    return;
                }
            }
        }
        System.out.println("Không tìm thấy dự án này!");
    }

    private static void addEmployeeToProject(){
        System.out.print("Nhập mã dự án: ");
        String projId = scanner.nextLine();
        Project proj = null;
        for (int i = 0; i < projCount; i++){
            if (projects[i].getProjectId().equals(projId)){
                proj = projects[i];
                break;
            }
        }

        if (proj == null){
            System.out.println("Không tìm thấy dự án!");
            return;
        }

        System.out.print("Nhập mã nhân viên cần thêm: ");
        String empId = scanner.nextLine();
        Employee emp = null;
        for (int i = 0; i < empCount; i++){
            if (employees[i].getEmployeeId().equals(empId)){
                emp = employees[i];
                break;
            }
        }

        if (emp == null){
            System.out.println("Không tìm thấy nhân viên này!");
            return;
        }

        if (proj.addEmployee(emp)){
            System.out.println("Thêm thành công!");
        } else {
            System.out.println("Thêm thất bại (có thể đã đầy hoặc trùng)");
        }


    }

    private static void searchProjectByName(){
        System.out.print("Nhập mã dự án cần tìm: ");
        String keyword = scanner.nextLine().toLowerCase();
        boolean found = false;
        for (int i = 0; i < projCount; i++){
            if (projects[i].getProjectId().toLowerCase().contains(keyword)){
                projects[i].displayData();
                found = true;
                break;
            }
        }
        if (!found) System.out.println("Không tìm thấy!");
    }

    private static void statisticRoleProjectByName(){
        for (int i = 0; i < projCount; i++){
            Project p = projects[i];
            System.out.println("Dự án " + p.getProjectName());
            int dev = 0, tester = 0, pm = 0, ba = 0;
            for (int j = 0; j < p.getEmployeeCount(); j++){
                switch (p.getEmployees()[i].getRole()){
                    case DEV -> dev++;
                    case TESTER -> tester++;
                    case BA -> ba++;
                    case PM -> pm++;
                }
            }
            System.out.printf("DEV: %d, TESTER: %d, PM: %d, BA: %d", dev, tester, pm, ba);
        }
    }

    private static void findRunningProjectNearestFinish(){
        Project nearest = null;
        long minDays = Long.MAX_VALUE;
        LocalDate today = LocalDate.now();
        for (int i = 0; i < projCount; i++){
            Project p = projects[i];
            if (p.getStatus() == Project.Status.RUNNING){
                long days = ChronoUnit.DAYS.between(today, p.getEndDate());
                if (days >= 0 && days < minDays){
                    minDays = days;
                    nearest = p;
                }
            }
        }
        if (nearest != null){
            System.out.println("Dự án gần kết thúc nhất:");
            nearest.displayData();
        } else {
            System.out.println("Không có dự án đang chạy.");
        }
    }

}
