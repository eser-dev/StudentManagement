package Service;

import Model.Student;

import java.util.ArrayList;

public class StudentService {
    private ArrayList<Student> students = new ArrayList<>();

    public boolean addStudent(Student student){
        if(student != null){

            if(this.hasSameId(student.getId())){
                return false;
            }

            students.add(student);
            return true;
        }
        return false;
    }

    public ArrayList<Student> showStudents(){
        return new ArrayList<>(students);
    }

    public Student findById(String id){
        if(id == null || id.isBlank()){
            return null;
        }
        for(Student student : students){
            if(student.getId().equals(id)){
                return student;
            }
        }
        return null;
    }

    public boolean editStudent(String id, String newName, int newAge, String newMajor){
        if(id == null || id.isBlank() || newName == null || newName.isBlank() || newMajor == null || newMajor.isBlank() || newAge <= 0 || newAge > 100){
            return false;
        }

        Student student = this.findById(id);
        if(student != null){
            student.setName(newName);
            student.setAge(newAge);
            student.setMajor(newMajor);
            return true;
        }
        return false;
    }

    public boolean removeStudent(String id){
        Student student = this.findById(id);
        if(student != null){
            students.remove(student);
            return true;
        }
        return false;
    }

    private boolean hasSameId(String id){
        if(id == null || id.isBlank()){
            return false;
        }
        for(Student student : students){
            if(student.getId().equals(id)){
                return true;
            }
        }
        return false;
    }

}
