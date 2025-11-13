package com.example.exam2.Controller;

import com.example.exam2.API.ApiResponse;
import com.example.exam2.Model.Teacher;
import com.example.exam2.Service.TeacherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/teacher")
@RequiredArgsConstructor
public class TeacherStudent {

    private final TeacherService teacherService;

    @GetMapping("/get")
    public ResponseEntity<?> getTeachers(){
        return ResponseEntity.status(200).body(teacherService.getTeacher());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addTeacher(@RequestBody @Valid  Teacher teacher, Errors errors){
        if(errors.hasErrors()){
            String message=errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        teacherService.addTeacher(teacher);
        return ResponseEntity.status(200).body(new ApiResponse("The Teacher Is Added Successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateTeacher(@PathVariable String id, @RequestBody @Valid Teacher teacher,Errors errors){
        if(errors.hasErrors()){
            String message=errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        boolean isUpdated= teacherService.updateTeacher(id,teacher);
        if(isUpdated){
            return ResponseEntity.status(200).body(new ApiResponse("The Teacher Is Updated Successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("The Teacher Is not Found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleletTeacher(@PathVariable String id){
        boolean isDeleted= teacherService.deleteTeacher(id);
        if(isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("The Teacher Is Deleted Successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("The Teacher Is not Found"));
    }

    @GetMapping("/get/teacher/{id}")
    public ResponseEntity<?> getTeacherById(@PathVariable String id){
        if(teacherService.getTeacherById(id)!=null){
            return ResponseEntity.status(200).body(teacherService.getTeacherById(id));
        }
        return ResponseEntity.status(400).body(new ApiResponse("The Teacher Is not Found"));
    }

    @GetMapping("/get/salary/{salary}")
    public ResponseEntity<?> getTeachersBySalary(@PathVariable int salary){
        if(!teacherService.getTeachersBySalary(salary).isEmpty()){
            return ResponseEntity.status(200).body(teacherService.getTeachersBySalary(salary));
        }
        return ResponseEntity.status(200).body(new ApiResponse("The Teacher IS Not Found"));
    }
 }
