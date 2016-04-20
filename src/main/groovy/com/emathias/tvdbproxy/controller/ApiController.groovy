package com.emathias.tvdbproxy.controller

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.client.RestTemplate

@RestController("api")
class ApiController {

    @RequestMapping("GetSeries")
    public ResponseEntity<?> getSeries(
            @RequestParam seriesname,
            @RequestParam(required = false, defaultValue = "en") language) {

        RestTemplate template = new RestTemplate();
        template.getForEntity("", String.class);

        return ResponseEntity.ok("not implemented");
    }
}
