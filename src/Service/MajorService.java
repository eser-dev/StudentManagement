package Service;

import java.util.Set;
import java.util.HashSet;

public class MajorService {
    private Set<String> majors = new HashSet<>();

    public boolean addMajor(String major){
        if(major == null || major.isBlank()){
            return false;
        }
        if(majors.contains(major)){
            return false;
        }
        majors.add(major);
        return true;
    }

    public Set<String> showMajors(){
        return new HashSet<>(majors);
    }

    public boolean removeMajor(String major){
        if(major == null || major.isBlank()){
            return false;
        }
        if(!majors.contains(major)){
            return false;
        }
        majors.remove(major);
        return true;
    }




    public static void main(String args[]){
        MajorService majors = new MajorService();
        majors.addMajor("Java");
        majors.addMajor("Python");

        System.out.println(majors.removeMajor("Java"));
        System.out.println(majors.removeMajor("Java"));
        System.out.println(majors.showMajors());
    }
}
