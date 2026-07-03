package transaction.engine.service;

import transaction.engine.domain.Account;
import transaction.engine.repository.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;

@Service
public class TransactionService {
    private final AccountRepository accountRepository;

    public TransactionService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Transactional
    public void transfer(
            String sourceAccountNumber,
            String destinationAccountNumber,
            BigDecimal transferredAmount
    ) {
        // The transferred amount must be greater than zero.
        if (transferredAmount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("The transfer amount must be greater than zero.");
        }

        // Check if source and destination accounts exists
        Account sourceAccount = accountRepository.findByAccountNumber(sourceAccountNumber)
                .orElseThrow(() -> new RuntimeException("Source account not found."));
        Account destinationAccount = accountRepository.findByAccountNumber(destinationAccountNumber)
                .orElseThrow(() -> new RuntimeException("Destination account not found."));

        // Check source account balance
        if (sourceAccount.getBalance().compareTo(transferredAmount) < 0) {
            throw new RuntimeException("Insufficient funds");
        }

        // Performs the debit and credit in memory.
        sourceAccount.setBalance(sourceAccount.getBalance().subtract(transferredAmount));
        destinationAccount.setBalance(destinationAccount.getBalance().add(transferredAmount));

        // Persist the values in the database
        accountRepository.save(sourceAccount);
        accountRepository.save(destinationAccount);
    }
}
