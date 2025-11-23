package gov.om.tra.it.demo;

import com.fasterxml.jackson.databind.json.JsonMapper;
import org.springframework.web.bind.annotation.*;

import java.util.Random;
import java.util.random.RandomGenerator;

@RestController
public class HelloController {
    @GetMapping("/hello")
    public String sayHello(@RequestParam String name){
        if(name.isEmpty()){
            return "Hello Guest";
        }
        return "Hello "  +  name;
    }

    @GetMapping("/sum")
    public int addition(@RequestParam int a, @RequestParam int b){
        return a+b;
    }

    @GetMapping("/info")
    public Info getInfo(){
        return new Info("Horiya","Muscat","Arabic");
    }

    @GetMapping("/greet")
    public String greetMessage(@RequestParam String name){
        return "Greet " +  name;
    }

    @GetMapping("/upper")
    public String upperText(@RequestParam String text){
        return text.toUpperCase();
    }
    @GetMapping("/random")
    public double randomNumber(){
        Random rand=new Random();
        return rand.nextInt(100)+1;
    }
//    @PostMapping("/create/{name}")
//    public String createUser(@PathVariable String name){
//
//        return name;
//    }

}
