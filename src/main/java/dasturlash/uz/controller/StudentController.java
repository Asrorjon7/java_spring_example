package dasturlash.uz.controller;

import dasturlash.uz.dto.StudentDTO;
import dasturlash.uz.entity.StudentEntity;
import dasturlash.uz.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {
    @Autowired
    private StudentService studentService;
    @PostMapping("/create")
    private ResponseEntity<StudentDTO> create(@RequestBody StudentDTO studentDTO){
        StudentDTO result= studentService.create(studentDTO);
        return ResponseEntity.ok(result);
    }
    @GetMapping("/all")
    private ResponseEntity<List<StudentDTO>> all(){
        return  ResponseEntity.ok(studentService.getAll());
    }
}
