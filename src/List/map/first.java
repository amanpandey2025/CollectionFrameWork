package List.map;

import java.util.HashMap;
import java.util.Set;

public class first {
    public static void main(String[] args) {
        HashMap<Integer,String> student = new HashMap<>();
        student.put(1,"aman pandey");
        student.put(2,"rockey pandey");
        student.put(3,"uttkarsh pandey");
        student.put(4,"Sankalp pandey");
        student.put(5,"sarthak pandey");
        System.out.println(student);
        System.out.println(student.get(3));
        student.remove(2);
        System.out.println(student);
        for(int i : student.keySet()){
            System.out.println(student.get(i));
        }

    }

}
