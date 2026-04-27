package com.btg.funds.service;

import com.btg.funds.domain.AppUser;
import com.btg.funds.domain.Fund;
import com.btg.funds.domain.FundSubscription;
import com.btg.funds.domain.FundTransaction;
import com.btg.funds.domain.TransactionType;
import com.btg.funds.exception.InsufficientFundsException;
import com.btg.funds.exception.ResourceNotFoundException;
import com.btg.funds.repository.AppUserRepository;
import com.btg.funds.repository.FundRepository;
import com.btg.funds.repository.FundSubscriptionRepository;
import com.btg.funds.repository.FundTransactionRepository;
import com.btg.funds.web.dto.FundResponse;
import com.btg.funds.web.dto.SubscribeResponse;
import com.btg.funds.web.dto.TransactionResponse;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class FundService {

    private final AppUserRepository userRepository;
    private final FundRepository fundRepository;
    private final FundSubscriptionRepository subscriptionRepository;
    private final FundTransactionRepository transactionRepository;
    private final NotificationService notificationService;

    public FundService(AppUserRepository userRepository,
                       FundRepository fundRepository,
                       FundSubscriptionRepository subscriptionRepository,
                       FundTransactionRepository transactionRepository,
                       NotificationService notificationService) {
        this.userRepository = userRepository;
        this.fundRepository = fundRepository;
        this.subscriptionRepository = subscriptionRepository;
        this.transactionRepository = transactionRepository;
        this.notificationService = notificationService;
    }

    public List<FundResponse> listFunds() {
        return fundRepository.findAll().stream().map(FundResponse::from).toList();
    }

    public List<TransactionResponse> getTransactions(String email) {
        return transactionRepository.findByUserEmailOrderByCreatedAtDesc(email).stream().map(TransactionResponse::from).toList();
    }

    public List<TransactionResponse> getAllTransactions() {
        return transactionRepository.findAll().stream().map(TransactionResponse::from).toList();
    }

    @Transactional
    public SubscribeResponse subscribe(String email, Long fundId) {
        AppUser user = getUser(email);
        Fund fund = getFund(fundId);

        if (subscriptionRepository.findByUserEmailAndFundIdAndActiveTrue(email, fundId).isPresent()) {
            throw new com.btg.funds.exception.BusinessRuleException("The user is already subscribed to this fund");
        }

        BigDecimal minimumAmount = fund.getMinimumAmount();
        BigDecimal currentBalance = user.getBalance();
        if (currentBalance.compareTo(minimumAmount) < 0) {
            throw new InsufficientFundsException("No tiene saldo disponible para vincularse al fondo " + fund.getName());
        }

        user.decreaseBalance(minimumAmount);
        FundSubscription subscription = new FundSubscription(user, fund);
        FundTransaction transaction = new FundTransaction(user, fund, TransactionType.OPEN, minimumAmount, currentBalance, user.getBalance());

        subscriptionRepository.save(subscription);
        transactionRepository.save(transaction);
        userRepository.save(user);
        notificationService.notifySubscription(user, fund, minimumAmount);
        return SubscribeResponse.from(transaction, user.getBalance());
    }

    @Transactional
    public SubscribeResponse cancel(String email, Long fundId) {
        AppUser user = getUser(email);
        Fund fund = getFund(fundId);

        FundSubscription subscription = subscriptionRepository.findByUserEmailAndFundIdAndActiveTrue(email, fundId)
                .orElseThrow(() -> new ResourceNotFoundException("No active subscription found for fund " + fund.getName()));

        BigDecimal balanceBefore = user.getBalance();
        BigDecimal refund = fund.getMinimumAmount();
        user.increaseBalance(refund);
        subscription.close();

        FundTransaction transaction = new FundTransaction(user, fund, TransactionType.CANCEL, refund, balanceBefore, user.getBalance());
        subscriptionRepository.save(subscription);
        transactionRepository.save(transaction);
        userRepository.save(user);
        return SubscribeResponse.from(transaction, user.getBalance());
    }

    private AppUser getUser(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    private Fund getFund(Long fundId) {
        return fundRepository.findById(fundId)
                .orElseThrow(() -> new ResourceNotFoundException("Fund not found"));
    }
}
