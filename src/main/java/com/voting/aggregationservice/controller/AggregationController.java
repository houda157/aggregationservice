package com.voting.aggregationservice.controller;

import com.voting.aggregationservice.dto.ResultDto;
import com.voting.aggregationservice.dto.UpdateResultRequest;
import com.voting.aggregationservice.service.AggregationService;
import com.voting.aggregationservice.service.ReconciliationJob;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/results")
public class AggregationController {

    @Autowired
    private AggregationService aggregationService;

    @Autowired
    private ReconciliationJob reconciliationJob;

    @PostMapping("/update")
    public ResponseEntity<ResultDto> updateResult(@RequestBody UpdateResultRequest request) {
        return ResponseEntity.ok(aggregationService.updateResult(request));
    }

    @GetMapping("/{pollId}")
    public ResponseEntity<ResultDto> getResults(@PathVariable Long pollId) {
        return ResponseEntity.ok(aggregationService.getResults(pollId));
    }

    @GetMapping
    public ResponseEntity<List<ResultDto>> getAllResults() {
        return ResponseEntity.ok(aggregationService.getAllResults());
    }

    @PostMapping("/reconcile")
    public ResponseEntity<String> reconcile() {
        reconciliationJob.runNow();
        return ResponseEntity.ok("Reconciliation triggered");
    }
}
