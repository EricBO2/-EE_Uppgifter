package se.sti.demo.lection_1;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;


@Service
@Profile("prod")
public class JpaStudentService implements StudentService {
    @Override
    public String getStudentInfo (Long id){
        return "Hello from JPA (id = " + id + ")";
    }
}
