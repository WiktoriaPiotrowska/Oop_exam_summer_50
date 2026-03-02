package exception;


import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GlobalExceptionHandler {


    @PostMapping("/addService")
    public String addService(@RequestBody Service service){}
    return "Details added";
}