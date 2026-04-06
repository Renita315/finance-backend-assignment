package com.finance.service;

import com.finance.model.Record;
import com.finance.repo.RecordRepo;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class FinanceService {

    private final RecordRepo recordRepo;

    public FinanceService(RecordRepo recordRepo) {
        this.recordRepo = recordRepo;
    }

    public Record addRecord(Record r) {
        return recordRepo.save(r);
    }

    public List<Record> getAllRecords() {
        return recordRepo.findAll();
    }

    public Map<String, Double> getSummary() {
        List<Record> records = recordRepo.findAll();
        double income = 0, expense = 0;

        for (Record r : records) {
            if ("INCOME".equalsIgnoreCase(r.getType())) {
                income += r.getAmount();
            } else {
                expense += r.getAmount();
            }
        }

        Map<String, Double> map = new HashMap<>();
        map.put("income", income);
        map.put("expense", expense);
        map.put("balance", income - expense);
        return map;
    }
}
