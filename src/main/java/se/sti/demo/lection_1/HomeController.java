package se.sti.demo.lection_1;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/hello")
    public String test(){

        return "redirect:/home.html";
    }
}
