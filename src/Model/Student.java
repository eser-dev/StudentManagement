package Model;
public class Student{

    private String id;
    private String name;
    private int age;
    private String major;

    public Student(String id, String name, int age, String major){

        if(id == null || id.isBlank() || name == null || name.isBlank() || major == null || major.isBlank()){
            throw new IllegalArgumentException("Không thể tạo object vì không có dữ liệu hợp lệ");
        }

        if(age <= 0 || age > 100){
            throw new IllegalArgumentException("Không thể tạo object vì tuổi không hợp lệ");
        }

        this.id = id;
        this.setName(name);
        this.setAge(age);
        this.setMajor(major);
    }

    public String getId(){
        return this.id;
    }
    // public boolean setId(String id){
    //     if(id == null || id.isBlank()){
    //         return false;
    //     }
    //     this.id = id;
    //     return true;
    // }

    public String getName(){
        return this.name;
    }
    public boolean setName(String name){
        if(name == null || name.isBlank()){
            return false;
        }
        this.name = name;
        return true;
    }

    public int getAge(){
        return this.age;
    }
    public boolean setAge(int age){
        if(age <= 0 || age > 100){
            return false;
        }
        this.age = age;
        return true;
    }

    public String getMajor(){
        return this.major;
    }
    public boolean setMajor(String major){
        if(major == null || major.isBlank()){
            return false;
        }
        this.major = major;
        return true;
    }

    public String toString(){
        return this.getId() + ": " + this.getName() + ", " + this.getAge() + ", " + this.getMajor() + "."; 
    }

    @Override
    public boolean equals(Object obj){
        if(obj == this){
            return true;
        }

        if(obj == null || obj.getClass() != this.getClass()){
            return false;
        }

        Student student = (Student) obj;
        return this.id.equals(student.getId());
    }

    // if 2 students have the same id -> they're the same
    @Override
    public int hashCode(){
        return this.id.hashCode();
    }
}