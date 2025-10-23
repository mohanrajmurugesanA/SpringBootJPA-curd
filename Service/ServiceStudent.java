package com.example.SpringBootJPA.CURD.Service;

import com.example.SpringBootJPA.CURD.model.Student;
import com.example.SpringBootJPA.CURD.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceStudent {

    @Autowired
private StudentRepository studentRepository;

    //get  all the data.
    public List<Student> getAllStudent() {
       return studentRepository.findAll();
    }

    //add the data to DB
    public void addData(Student student) {
        studentRepository.save(student);
    }

    //get the data by rollnumber
    public Student getSingleValue(int rno) {
        return studentRepository.findById(rno).orElse(null );
    }


//Update the data..
    public void getUpdateData(Student student) {
         studentRepository.save(student);
    }

    //data was deleted method
    public void deletData(int rno) {
        studentRepository.deleteById(rno);
    }

    //delete all the data from DB
    public void deleteDataAll() {
        studentRepository.deleteAll();
    }

    //get all the gender
    public List<Student> getAllGender(String gender) {
   return studentRepository.findByGender(gender);
    }

    //post  the gender and email.
    public List<Student> getGenderAndDob( String email , String gender) {
        return studentRepository.findByGenderAndDob(email,gender);
    }
}
