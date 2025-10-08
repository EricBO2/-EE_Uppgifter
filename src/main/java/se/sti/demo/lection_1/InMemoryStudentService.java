package se.sti.demo.lection_1;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;


@Service
@Profile("dev")
public class InMemoryStudentService implements StudentService {
    @Override
    public String getStudentInfo(Long id){
        return "Hello from InMemoryStudentService (id = " + id + ")";
    }

}
