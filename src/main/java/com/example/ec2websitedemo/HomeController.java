package com.example.ec2websitedemo;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {

        return """
                <!DOCTYPE html>
                <html>
                <head>
                    <title>My Spring Boot App</title>
                </head>
                <body>
                    <h1>Hello from Spring Boot!</h1>
                    <p>This HTML page was sent by the Spring Boot server.</p>
                </body>
                </html>
                """;
    }
}
