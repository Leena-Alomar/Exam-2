package com.example.exam2.Service;

import com.example.exam2.Model.Student;
import com.example.exam2.Model.Teacher;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class StudentService {

    ArrayList<Student> students =new ArrayList<>();

    public ArrayList getStudents(){
        return students;
    }

    public void addStudent(Student student){
        students.add(student);
    }

    public boolean updateStudent(String id,Student student){
        for(int i=0;i< students.size();i++){
            if(students.get(i).getId().equals(id)){
                students.set(i,student);
                return true;
            }
        }
        return false;
    }


    public boolean deleteStudent(String id){
        for(int i=0;i< students.size();i++){
            if(students.get(i).getId().equals(id)){
                students.remove(i);
                return true;
            }
        }
        return false;
    }

    public Student getStudentByName(String name){
        for(Student s:students){
            if(s.getName().equalsIgnoreCase(name)){
                return s;
            }
        }
        return null;
    }

    public ArrayList<Student> getStudentsByMjor(String major){
        ArrayList<Student> studentMajor=new ArrayList<>();
        for(Student s:students){
            if(s.getMajor().equalsIgnoreCase(major)){
                studentMajor.add(s);
            }
        }
        return studentMajor;
    }
}
