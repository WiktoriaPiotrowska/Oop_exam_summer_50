package Controller;

import org.apache.catalina.Service;
import org.jspecify.annotations.Nullable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.security.Provider;

@RestController("/addServices")
public class ServiceController {
    private final ServiceController serviceController;
    
    public ServiceController(ServiceController serviceController) {this.serviceController = serviceController; }

    
    public static ResponseEntity<Service> addService(@Valid @RequestBody Service service)
    {
        Service ServiceController;
        Service saved = ServiceController.addService(ServiceController);
     return new ResponseEntity<>(saved, HttpStatus.OK);
    }
    
    @GetMapping("/addServices")
    public ResponseEntity<Service> addServices()
    {
        return ResponseEntity.ok(ServiceController.getAllProducts());
    }

    private static @Nullable Service getAllProducts() {
    }

}
