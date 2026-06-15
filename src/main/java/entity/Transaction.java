package entity;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;


@AllArgsConstructor
@Getter
public class Transaction {

    private Long transactionId;
    private Long customerId;
    private Double amount;
    private LocalDate transactionDate;
}
