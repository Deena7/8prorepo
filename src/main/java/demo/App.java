package demo;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.*;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication
@RestController
public class App {
    @GetMapping("/")
    public String hello() {
        return "<h1>Hello from Kubernetes!</h1>";
    }
    public static void main(String[] args){SpringApplication.run(App.class, args);}
}

