package repository;


import entity.Transaction;

import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class TransactionRepository {

    public List<Transaction> getTransaction()
    {

      return List.of(new Transaction(1L,1L,120.0, LocalDate.of(2025,05,02)),
             new Transaction(2L, 1L, 80.0,
                     LocalDate.of(2025, 2, 15)) ,
              new Transaction (3L,1L,1000.0,LocalDate.of(2025,3,5)),
              new Transaction (4L,1L,200.0,LocalDate.of(2025,01,02))
              );
    }
}
