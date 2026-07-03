package transaction.engine.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import transaction.engine.controller.dto.TransferRequest;
import transaction.engine.service.TransactionService;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping("transfer")
    public ResponseEntity<String> transfer(@Valid @RequestBody TransferRequest request) {
        transactionService.transfer(
                request.sourceAccountNumber(),
                request.destinationAccountNumber(),
                request.transferredAmount()
        );
        return ResponseEntity.ok("Transfer successfully completed!");
    }
}
