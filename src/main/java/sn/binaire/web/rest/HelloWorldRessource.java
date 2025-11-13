package sn.binaire.web.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class HelloWorldRessource {

    @GetMapping("/helloworld")
    public String helloWorld() {
        return "je suis MS1";
    }
}
