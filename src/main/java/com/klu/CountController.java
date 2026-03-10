package com.klu;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CountController {

    int count = 0;

    @GetMapping("/count")
    public int getCount() {
        count++;
        return count;
    }
}