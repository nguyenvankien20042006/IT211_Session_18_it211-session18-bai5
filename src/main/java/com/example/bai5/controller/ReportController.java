package com.example.bai5.controller;

import com.example.bai5.model.dto.response.ApiDataResponse;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/reports")
@AllArgsConstructor
public class ReportController {
    @GetMapping("/revenue")
    public ResponseEntity<ApiDataResponse<?>> getRevenue(
            @RequestParam(value = "type", defaultValue = "month") String type
    ) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true, "Get revenue successfully", null, HttpStatus.OK
        ), HttpStatus.OK);
    }
}
