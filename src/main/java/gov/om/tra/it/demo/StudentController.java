package gov.om.tra.it.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@RestController
public class StudentController {
    private List<Student> studentList=new ArrayList<>();

    @PostMapping("/createStudent")
    public Student createStudent(@RequestBody Student student){
        student.setId("123");
        student.setCreatedData(new Date());
        student.setActive(true);
        studentList.add(student);
        return student;
    }
    @GetMapping("/getAll")
    public List<Student> getStudent(){
        return studentList;
    }
}
