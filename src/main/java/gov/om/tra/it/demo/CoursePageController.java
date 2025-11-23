package gov.om.tra.it.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Controller
public class CoursePageController {
    List<Courses> courses = new ArrayList<>();

    @GetMapping("/")
    public String index(Model model){
        model.addAttribute("courses", courses); // for form binding
        return "result";
    }
    @GetMapping("/home")
    public String homePage(Model model){
        model.addAttribute("courses", courses); // for form binding
        model.addAttribute("Course", new Courses()); // for form binding
        return "home";
    }
    int seq=1;
    @PostMapping("/createCourse")
    public String createCourse(@ModelAttribute Courses course, Model model){
        course.setSeq(seq++);
        course.setCreatedData(new Date());
        course.setActive(true);
        courses.add(course);
//        System.out.println("Courses list: " + courses);

        model.addAttribute("courses",courses);
        return "result";
    }

    @GetMapping("/update/{id}")
    public String updateCourse(Model model ,@PathVariable String id){
        for(Courses course:courses){
            if(course.courseId.equals(id)){
                model.addAttribute("course",course);
                courses.remove(course);
                return "update";
            }

        }
        return "home";

    }
    @PostMapping("/updateCourse")
    public String updateCourseId(Model model ,@ModelAttribute Courses course){
        course.setUpdatedData(new Date());
        course.setActive(true);
        courses.add(course);
        model.addAttribute("courses",courses);
        return "result";
    }
    @GetMapping("/delete/{id}")
    public String deleteCourse(Model model ,@PathVariable String id){
        for(Courses course:courses){
            if(course.courseId.equals(id)){
                model.addAttribute("courses",courses);
                courses.remove(course);
                return "result";
            }

        }

        return "home";
    }

}
