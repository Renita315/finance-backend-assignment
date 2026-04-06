package com.finance.controller;

import com.finance.model.Record;
import com.finance.service.FinanceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class FinanceController {

    private final FinanceService service;

    public FinanceController(FinanceService service) {
        this.service = service;
    }

    @PostMapping("/records")
    public Record create(@RequestBody Record r) {
        return service.addRecord(r);
    }

    @GetMapping("/records")
    public List<Record> getAll() {
        return service.getAllRecords();
    }

    @GetMapping("/dashboard")
    public Map<String, Double> summary() {
        return service.getSummary();
    }
}
