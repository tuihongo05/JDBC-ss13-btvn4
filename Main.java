package presentation;

import entity.Student;
import entity.StudentManagement;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentManagement studentManagement = new StudentManagement();
        try {
            while (true) {
                System.out.println("\n===== QUAN LY SINH VIEN =====");
                System.out.println("1. Hien thi danh sach sinh vien");
                System.out.println("2. Them sinh vien");
                System.out.println("3. Cap nhat sinh vien");
                System.out.println("4. Tim sinh vien theo ID");
                System.out.println("5. Xoa sinh vien");
                System.out.println("0. Thoat");
                System.out.print("Nhap lua chon: ");

                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    // 1. Hien thi danh sach
                    case 1:
                        List<Student> students =
                                studentManagement.getAllStudents();
                        if (students.isEmpty()) {
                            System.out.println("Danh sach sinh vien trong.");
                        } else {
                            System.out.println("\n===== DANH SACH SINH VIEN =====");
                            students.forEach(System.out::println);
                        }
                        break;

                    // 2. Them sinh vien
                    case 2:
                        System.out.print("Nhap ho ten: ");
                        String fullName = scanner.nextLine();
                        System.out.print("Nhap ngay sinh (yyyy-MM-dd): ");
                        LocalDate dateOfBirth =
                                LocalDate.parse(scanner.nextLine());
                        System.out.print("Nhap email: ");
                        String email = scanner.nextLine();

                        studentManagement.addStudent(
                                fullName,
                                dateOfBirth,
                                email
                        );
                        System.out.println("Them sinh vien thanh cong!");
                        break;

                    // 3. Cap nhat sinh vien
                    case 3:
                        System.out.print("Nhap ID sinh vien can cap nhat: ");
                        int updateId =
                                Integer.parseInt(scanner.nextLine());
                        System.out.print("Nhap ho ten moi: ");
                        String newName = scanner.nextLine();
                        System.out.print("Nhap ngay sinh moi (yyyy-MM-dd): ");
                        LocalDate newDateOfBirth =
                                LocalDate.parse(scanner.nextLine());
                        System.out.print("Nhap email moi: ");
                        String newEmail = scanner.nextLine();
                        studentManagement.updateStudent(
                                updateId,
                                newName,
                                newDateOfBirth,
                                newEmail
                        );
                        System.out.println("Cap nhat thanh cong!");
                        break;

                    // 4. Tim sinh vien theo ID
                    case 4:
                        System.out.print("Nhap ID sinh vien can tim: ");
                        int searchId = Integer.parseInt(scanner.nextLine());
                        Student student = studentManagement.findStudentById(searchId);
                        if (student != null) {
                            System.out.println(student);
                        } else {
                            System.out.println("Khong tim thay sinh vien!");
                        }
                        break;

                    // 5. Xoa sinh vien
                    case 5:
                        System.out.print("Nhap ID sinh vien can xoa: ");
                        int deleteId = Integer.parseInt(scanner.nextLine());
                        Student studentToDelete = studentManagement.findStudentById(deleteId);

                        if (studentToDelete != null) {
                            studentManagement.deleteStudent(deleteId);
                            System.out.println("Xoa sinh vien thanh cong!");
                        } else {
                            System.out.println("Khong tim thay sinh vien!");
                        }
                        break;

                    // 0. Thoat
                    case 0:
                        System.out.println("Thoat chuong trinh!");
                        return;

                    // Lua chon khong hop le
                    default:
                        System.out.println("Lua chon khong hop le!");
                }
            }
        } catch (Exception e) {
            System.out.println("Loi: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
