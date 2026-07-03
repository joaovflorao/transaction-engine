package transaction.engine.controller.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public record TransferRequest (
        @NotNull(message = "The source account is mandatory.")
        String sourceAccountNumber,

        @NotNull(message = "The destination account is mandatory.")
        String destinationAccountNumber,

        @NotNull(message = "The transferred amount is mandatory.")
        @Positive(message = "The transferred amount must be greater than zero.")
        BigDecimal transferredAmount
) {}
