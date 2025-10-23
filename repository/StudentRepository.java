package com.example.SpringBootJPA.CURD.repository;

import com.example.SpringBootJPA.CURD.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student,Integer> {

    //get all the gender method.
 List<Student>findByGender(String gender);


 //get the gender and email
    @Query(nativeQuery = true, value = "SELECT * FROM student WHERE email=:email AND gender =:gender")
    List<Student>findByGenderAndDob( @Param("email")String email , @Param("gender")String gender);
}
