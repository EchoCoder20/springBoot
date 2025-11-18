package gov.om.tra.it.demo;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
public class Course {
    HashMap<Integer,String> courses=new HashMap<>();
    int courseId=1;

    @PostMapping("/courses")
    public String createCourse(@RequestParam String name){
        courses.put(courseId++,name);
        return "added";
    }

    @GetMapping("/courses")
    public HashMap<Integer,String> getCourses(){
        return courses;
    }
    @GetMapping("/courses/{id}")
    public String getCoursesById(@PathVariable int id){
        for(int courseId: courses.keySet()){
            if(courseId==id){
                return courses.get(courseId);
            }
        }
      return "No course with this ID";
    }

    @PutMapping("/courses/{id}")
    public HashMap<Integer,String> updateCourse(@PathVariable int id, @RequestParam String name){
        for(Map.Entry<Integer, String> course: courses.entrySet()){
            if(course.getKey().equals(id)){
                course.setValue(name);
            }
        }

        return courses;
    }

    @DeleteMapping("/courses/{id}")
    public String deleteCourse(@PathVariable int id){
        courses.remove(id);
        return "Successfully Removed";
    }

}
