package com.hms.controller;

import com.hms.dto.BillRequest;
import com.hms.entity.Bill;
import com.hms.service.BillingService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/bills")
public class BillController {
    private final BillingService service;
    public BillController(BillingService service) { this.service = service; }
    @GetMapping public List<Bill> all() { return service.findAll(); }
    @PostMapping public Bill create(@Valid @RequestBody BillRequest request) { return service.create(request); }
}
