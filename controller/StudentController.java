package com.example.SpringBootJPA.CURD.controller;

import com.example.SpringBootJPA.CURD.Service.ServiceStudent;
import com.example.SpringBootJPA.CURD.model.Student;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    private ServiceStudent studentservice;


    //get the date from the list of DB..
    @GetMapping("/student")
    public List<Student> getAllStudent(){
        return studentservice.getAllStudent();
    }

    //add the data to DB
    @PostMapping("/student")
    public ResponseEntity<String> addData(@RequestBody  Student student){
        studentservice.addData(student);
        return new ResponseEntity<>("Data is added",HttpStatus.CREATED);
    }

    //get the data by rollnumber.
    @GetMapping("/student/{rno}")
    public ResponseEntity< Student> getSingelValue(@PathVariable("rno")int rno){
        Student st=studentservice.getSingleValue(rno);
        if(st==null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }else{
            return  new ResponseEntity<>(st,HttpStatus.OK);
        }
    }

    //update the data.
    @PutMapping("/student")
    public String updateData(@RequestBody Student student){
        studentservice.getUpdateData(student);
       return "data updated.." ;
    }

    //delete the data from DB
    @DeleteMapping("/student/{rno}")
    public String deleteData(@PathVariable int rno){
        studentservice.deletData(rno);
        return "data is deleted..";
    }

    //delete all the record from DB
    @DeleteMapping("/student/all")
    public String deleteDataAll(){
        studentservice.deleteDataAll();
        return "All data is deleted.";
    }

    //get the only gender by the user defiend method
    @GetMapping("/student/gender/{gender}")
    public List<Student> getAllGenter(@PathVariable ("gender") String gender){
        return studentservice.getAllGender(gender);
    }

    //get the gender and email by user defiend method
    @PostMapping ("/student/find")
    public List<Student>getGenderAndDob(@Param("email") String email,@Param("gender")String gender){
        return studentservice.getGenderAndDob(email,gender);
    }
}
