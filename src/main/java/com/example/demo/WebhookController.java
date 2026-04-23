package com.example.demo;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/webhook")
public class WebhookController {
@GetMapping
public String test() {
    return "Webhook is running 🚀";
}
@GetMapping("/{msg}")
public Map<String, String> testMessage(@PathVariable String msg) {

    String reply;

    if (msg.equalsIgnoreCase("hi")) {
        reply = "Hello";
    } else if (msg.equalsIgnoreCase("bye")) {
        reply = "Goodbye";
    } else {
        reply = "I don't understand";
    }

    return Map.of("reply", reply);
}
    @PostMapping
    public Map<String, String> handleMessage(@RequestBody Map<String, 
String> request) {

        String message = request.get("message");
        String reply;

        if (message.equalsIgnoreCase("hi")) {
            reply = "Hello";
        } else if (message.equalsIgnoreCase("bye")) {
            reply = "Goodbye";
        } else {
            reply = "I don't understand";
        }

        System.out.println("Incoming message: " + message);

        return Map.of("reply", reply);
    }
}
