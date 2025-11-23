package ma.ens.security.web;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class TestController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello USER – Token Valid!";
    }
}
