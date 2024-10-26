package Service.Impl;



import Dao.Dao;
import Pojo.Student;
import Service.StudentService;
import util.TheString;

import java.util.ArrayList;

public class StudentServiceImpl implements StudentService {
    Dao dao=new Dao();
    @Override
    public ArrayList<Student> selectAll() {
        ArrayList<Student> list=dao.getList();
        return list;
    }

    public int add(Student student) {
        //遍历表单求出最大值构建主键,同时判定唯一标识符是否重复
            //遍历表单
        ArrayList<Student> students= dao.getList();
            //求出最大值，并构建id
        String id= TheString.setId(students);
        student.setId(id);
            //查询用户名是否存在
        for(Student astudent:students){
            if (student.getName().equals(astudent.getName())){
                return 0;
            }
        }


        //插入数据
        int rows =dao.add(student);
        return rows;
    }

    public Student selectByName(String name){
        return dao.getByname(name);
    }




}
