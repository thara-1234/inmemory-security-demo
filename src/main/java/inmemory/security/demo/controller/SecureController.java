package inmemory.security.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

// Marks this class as a REST controller, so Spring will handle HTTP requests for it.
@RestController
public class SecureController {
    //exposes public and secure endpoints.// This method handles GET requests sent to "/secure/test"
    // It represents a secured endpoint that can be accessed only by authenticated users (based on security config)
    @GetMapping("/secure/test")
    public  String testEndPoint(){
        return "Successfully accessed secured endpoint";
    }
    // This method handles GET requests sent to "/public/test"
    // It represents a public endpoint that can be accessed by anyone without authentication
    @GetMapping("/public/test")
    public  String testPublicEndPoint(){
        return "Successfully accessed public endpoint";
    }

    // This method handles GET requests sent to "/admin/test"
    // It represents a secured endpoint that can be accessed only by admin
    @GetMapping("/admin/test")
    public  String adminTestEndPoint(){
        return "Successfully accessed by ADMIN";
    }
}
