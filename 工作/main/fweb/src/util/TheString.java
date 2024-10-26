package util;

import Pojo.Student;

import java.util.ArrayList;

public class TheString {


    public static  String setId(ArrayList<Student> students){
        Integer id=1;
//        for(int i=0;i<students.size();i++){
//            if(id<Integer.valueOf(students.get(i).getId())){
//                id=Integer.valueOf(students.get(i).getId())+1;
//            }
//        }

        for(Student student:students){
            if(id<Integer.valueOf(student.getId())){
                id=Integer.valueOf(student.getId());
            }
        }



        return String.valueOf(id);
    }

}
