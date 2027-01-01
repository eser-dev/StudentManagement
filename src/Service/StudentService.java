package Service;

import Model.Student;

import java.util.HashMap;

public class StudentService {
    private HashMap<String, Student> students = new HashMap<>();

    public boolean addStudent(Student student){
        if(student != null){

            if(this.hasSameId(student.getId())){
                return false;
            }

            students.put(student.getId(),student);
            return true;
        }
        return false;
    }

    public HashMap<String, Student> showStudents(){
        return new HashMap<>(students);
    }

    public Student findById(String id){
        if(id == null || id.isBlank()){
            return null;
        }
        if(students.containsKey(id)){
            return students.get(id);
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
            students.remove(student.getId());
            return true;
        }
        return false;
    }

    private boolean hasSameId(String id){
        if(id == null || id.isBlank()){
            return false;
        }
        if(students.containsKey(id)){
            return true;
        }
        return false;
    }

}
