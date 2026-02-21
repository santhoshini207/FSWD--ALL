package com.example.student_CRUD;

import java.util.List;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        
        StudentDAO dao = new StudentDAO();

//     // INSERT
//        Student s1 = new Student();
////        s1.setId(1);
//        s1.setName("Santhoshini");
//        s1.setDept("CSE");
//        s1.setMarks(90);
//        dao.saveStudent(s1);
//
//        Student s2 = new Student();
////        s2.setId(2);
//        s2.setName("Harshith");
//        s2.setDept("CSE");
//        s2.setMarks(99);
//        dao.saveStudent(s2);
//        
//        Student s3 = new Student();
////      s3.setId(2);
//      s3.setName("Pranav");
//      s3.setDept("CSE");
//      s3.setMarks(80);
//      dao.saveStudent(s3);
   // UPDATE
      Student s2 = new Student();
      s2.setId(2);
      s2.setName("Kamala");
      s2.setDept("ECE");
      s2.setMarks(90);
      dao.updateStudent(s2);
        
        

//        Student s2 = new Student();
////        s2.setId(2);
//        s2.setName("Kumar");
//        dao.saveStudent(s2);

        // UPDATE
//        Student s2 = new Student();
//        s2.setId(2);
//        s2.setName("kannan");
//        dao.updateStudent(s2);

        // DELETE
//        dao.deleteStudent(2);

        // READ (LIST)
        List<Student> list = dao.getAllStudents();
        for (Student s : list) {
        	System.out.println(s.getId() + " " + s.getName()+" "+s.getDept()+" "+s.getMarks());
        }

        System.out.println("***Operation Completed Successfully***");
    }
        
    }