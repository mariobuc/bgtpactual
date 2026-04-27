package com.btg.funds.web;

import com.btg.funds.service.FundService;
import com.btg.funds.web.dto.TransactionResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final FundService fundService;

    public AdminController(FundService fundService) {
        this.fundService = fundService;
    }

    @GetMapping("/transactions")
    @PreAuthorize("hasRole('ADMIN')")
    public List<TransactionResponse> allTransactions() {
        return fundService.getAllTransactions();
    }
}
