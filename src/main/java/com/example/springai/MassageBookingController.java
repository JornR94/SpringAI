package com.example.springai;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/massage")
public class MassageBookingController {

    private final MassageBookingService massageBookingService;

    @GetMapping
    public String askQuestion(@RequestParam String question) {
        IO.println("MassageBookingController GET with question: %s".formatted(question));
        return massageBookingService.askQuestion(question);
    }
}
