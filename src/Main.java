import Service.StudentService;
import Model.Student;

import java.util.Scanner;
import java.util.ArrayList;

public class Main{

    static StudentService students = new StudentService();
    static Scanner scan = new Scanner(System.in);

    public static void main(String args[]){


        // ========== STUDENT MANAGEMENT ==========
        // 1. Add student
        // 2. Show all students
        // 3. Find student by ID
        // 4. Edit student
        // 5. Remove student
        // 0. Exit
        // ========================================
        // Choose:

        int userChoice = 1;
        do{
            System.out.println("========== STUDENT MANAGEMENT ==========");
            System.out.println("1. Add student");
            System.out.println("2. Show all students");
            System.out.println("3. Find student by ID");
            System.out.println("4. Edit student");
            System.out.println("5. Remove student");
            System.out.println("0. Exit");
            System.out.println("========================================");
            System.out.print("Choose: ");
            userChoice = Integer.parseInt(scan.nextLine());

            switch(userChoice){
                case 0: 
                    System.out.println("Thoát chương trình");
                    break;
                case 1:
                    addStudent();
                    break;
                case 2:
                    showStudents();
                    break;
                case 3:
                    findStudentById();
                    break;
                case 4:
                    editStudent();
                    break;
                case 5:
                    removeStudent();
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ.");
            }


        }while(userChoice != 0);
    }

    
    public static boolean addStudent(){
        String id;
        String name;
        int age;
        String major;
        
        try{
            System.out.print("Nhập mã số sinh viên: ");
            id = scan.nextLine();
            System.out.print("Nhập tên: ");
            name = scan.nextLine();
            System.out.print("Nhập tuổi: ");
            age = Integer.parseInt(scan.nextLine());
            System.out.print("Nhập ngành: ");
            major = scan.nextLine();
        

            Student student = new Student(id, name, age, major);
            if(students.addStudent(student)){
                System.out.println("Thêm sinh viên thành công.");
                return true;
            }
            
        }catch(Exception e){
            System.out.println("Dữ liệu không hợp lệ");
        }
        System.out.println("Thêm sinh viên thất bại.");
        return false;
    }

    public static void showStudents(){
        ArrayList<Student> list = students.showStudents();
        System.out.println("=== STUDENTS ===");
        for(Student student : list){
            System.out.println(student.toString());
        }
    }

    public static void findStudentById(){
        String id;
        System.out.print("Nhập mã số sinh viên: ");
        id = scan.nextLine();
        Student student = students.findById(id);
        if(student != null){
            System.out.println(student.toString());
        }
        else{
            System.out.println("Không tìm thấy sinh viên.");
        }
    }

    public static void editStudent(){
        String id;
        System.out.print("Nhập mã số sinh viên: ");
        id = scan.nextLine();
        Student student = students.findById(id);
        if(student != null){
            String name;
            int age;
            String major;

            try{
                System.out.print("Nhập tên sinh viên: ");
                name = scan.nextLine();
                System.out.print("Nhập tuổi: ");
                age = Integer.parseInt(scan.nextLine());
                System.out.print("Nhập ngành: ");
                major = scan.nextLine();
                
                if(students.editStudent(student.getId(), name, age, major)){
                    System.out.println("Cập nhật sinh viên thành công.");
                }
                else{
                    System.out.println("Cập nhật sinh viên thất bại.");
                }
            }catch(Exception e){
                System.out.println("Dữ liệu không hợp lệ");
            }
        }
        else{
            System.out.println("Không tìm thấy sinh viên.");
        }
    }

    private static void removeStudent() {
        String id;
        System.out.print("Nhập mã số sinh viên: ");
        id = scan.nextLine();
        Student student = students.findById(id);
        if(student != null){
            students.removeStudent(student.getId());
            System.out.println("Xóa sinh viên thành công.");
        }
        else{
            System.out.println("Không tìm thấy sinh viên.");
        }
    }
}