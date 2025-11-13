package com.example.exam2.Controller;

import com.example.exam2.API.ApiResponse;
import com.example.exam2.Model.Student;
import com.example.exam2.Model.Teacher;
import com.example.exam2.Service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/student")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping("/get")
    public ResponseEntity<?> getStudents(){
        return ResponseEntity.status(200).body(studentService.getStudents());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addStudent(@RequestBody Student student, Errors errors){
        if(errors.hasErrors()){
            String message=errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        studentService.addStudent(student);
        return ResponseEntity.status(200).body(new ApiResponse("The Student Is Added Successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable String id, @RequestBody @Valid Student student, Errors errors){
        if(errors.hasErrors()){
            String message=errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        boolean isUpdated=studentService.updateStudent(id,student);
        if(isUpdated){
            return ResponseEntity.status(200).body(new ApiResponse("The Student Is Updated Successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("The Student Cannot Be Found"));
    }
    

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable String id){
        boolean isDeleted=studentService.deleteStudent(id);
        if(isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("The Student Is Deleted Successfully"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("The Student Cannot Be Found "));
    }

    @GetMapping("/get/student/{name}")
    public ResponseEntity<?> getStudentByName(@PathVariable String name){
        if(studentService.getStudentByName(name)!=null){
            return ResponseEntity.status(200).body(studentService.getStudentByName(name));
        }
        return ResponseEntity.status(400).body(new ApiResponse("The Student Cannot be Found"));
    }

    @GetMapping("/get/major/{major}")
    public ResponseEntity<?> getStudentByMjor(@PathVariable String major){
        if(!studentService.getStudentsByMjor(major).isEmpty()){
            return ResponseEntity.status(200).body(studentService.getStudentsByMjor(major));
        }
        return ResponseEntity.status(400).body(new ApiResponse("The Major Is Not Found"));
    }
}
