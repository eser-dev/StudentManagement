package Service;

import Model.Student;

import java.util.Queue;
import java.util.LinkedList;

public class SupportQueueService {
    private Queue<Student> queue = new LinkedList<>();

    public Queue<Student> showQueue(){
        return new LinkedList<>(queue);
    }

    public boolean addRequest(Student student){
        if(student == null){
            return false;
        }   

        for(Student s : queue){
            if(s.getId().equals(student.getId())){
                return false;
            }
        }

        queue.offer(student);
        return true;
    }

    public Student processNext(){
        return queue.poll();
    }

    public Student peekNext(){
        return queue.peek();
    }

    public static void main(String args[]){
        Student a = new Student("1", "Thái Anh", 21, "CNTT");
        Student b = new Student("2", "Ngọc Trân", 21, "CNTT");
        Student c = new Student("3", "Sang", 21, "CNTT");

        SupportQueueService queue = new SupportQueueService();
        queue.addRequest(a);
        queue.addRequest(b);
        queue.addRequest(c);

        System.out.println(queue.showQueue());

        System.out.println(queue.peekNext());

        System.out.println(queue.processNext());

        System.out.println(queue.showQueue());

    }

}
