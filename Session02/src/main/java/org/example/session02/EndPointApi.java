package org.example.session02;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//@Controller // trả về view
//@ResponseBody
@RestController // trả về JSON
public class EndPointApi {
    @GetMapping("/api/message")
    @ResponseStatus(HttpStatus.CREATED)
    public String getMessage() {
        return "Hello, this is a message from the API!";
    }

//CRUD
//    5 method trong CRUD
//    Quản lý sinh viên
//    Lấy danh sách sinh viên: GET /api/students
    @GetMapping("/api/students")
    public List<String> getAllStudents(){
        return null;
    }

    @GetMapping("/api/students/{id}")
    public List<String> getStudentById(@PathVariable("id") Long id){
        return null;
    }

    @DeleteMapping("/api/students/{id}")
    public List<String> deleteStudentById(@PathVariable("id") Long id){
        return null;
    }

}
