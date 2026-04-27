package com.btg.funds.web;

import com.btg.funds.service.FundService;
import com.btg.funds.web.dto.CancelRequest;
import com.btg.funds.web.dto.FundResponse;
import com.btg.funds.web.dto.SubscribeRequest;
import com.btg.funds.web.dto.SubscribeResponse;
import com.btg.funds.web.dto.TransactionResponse;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class FundController {

    private final FundService fundService;

    public FundController(FundService fundService) {
        this.fundService = fundService;
    }

    @GetMapping("/funds")
    public List<FundResponse> funds() {
        return fundService.listFunds();
    }

    @PostMapping("/funds/subscribe")
    public SubscribeResponse subscribe(@Valid @RequestBody SubscribeRequest request, Authentication authentication) {
        return fundService.subscribe(authentication.getName(), request.fundId());
    }

    @PostMapping("/funds/cancel")
    public SubscribeResponse cancel(@Valid @RequestBody CancelRequest request, Authentication authentication) {
        return fundService.cancel(authentication.getName(), request.fundId());
    }

    @GetMapping("/transactions")
    public List<TransactionResponse> transactions(Authentication authentication) {
        return fundService.getTransactions(authentication.getName());
    }
}
