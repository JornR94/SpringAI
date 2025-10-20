package com.example.springai;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/massage")
public class MassageBookingController {

    private final MassageBookingService massageBookingService;

    @GetMapping
    public String askQuestion(
            @RequestParam String question,
            @RequestHeader(value = "Time-Zone") String timeZoneHeader
    ) {
        IO.println("MassageBookingController GET with question: %s".formatted(question));
        return massageBookingService.askQuestion(question, timeZoneHeader.trim());
    }
}
