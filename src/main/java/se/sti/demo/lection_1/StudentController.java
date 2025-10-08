package se.sti.demo.lection_1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/student")
    public String getStudent() {
        return studentService.getStudentInfo(1L);
    }
}


//jag kunde inte få den här sista att funka jag tror att det är på gurnd av något som hände under migration
//detta verka ha let till att spring boot inte känner igen min application.properties