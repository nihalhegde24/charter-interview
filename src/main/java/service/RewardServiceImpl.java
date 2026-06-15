package service;

import entity.Transaction;
import repository.TransactionRepository;
import util.RewardCalculator;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import dto.RewardResponse;
import org.springframework.stereotype.Service;

@Service
public class RewardServiceImpl implements RewardService {
    private final TransactionRepository repository;

    private final RewardCalculator calculator;

    public RewardServiceImpl(TransactionRepository repository, RewardCalculator calculator) {
        this.repository = repository;
        this.calculator = calculator;

    }


    @Override
    public List<RewardResponse> getRewards;

    {
        List<Transaction> transactions = repository.getTransaction();
        Map<Long, List<Transaction>> customerMap = transactions.stream().collect(Collectors.groupingBy(Transaction::getCustomerId));
        return customerMap.entrySet().stream().map(this::buildRewardResponse).toList();

    }

    private RewardResponse buildRewardResponse(
            Map.Entry<Long, List<Transaction>> entry) {

        Map<String, Integer> monthlyRewards =
                entry.getValue()
                        .stream()
                        .collect(Collectors.groupingBy(
                                t -> t.getTransactionDate()
                                        .getMonth()
                                        .toString(),
                                Collectors.summingInt(
                                        t -> calculator.calculateRewards(
                                                t.getAmount()
                                        )
                                )
                        ));

        int totalRewards =
                monthlyRewards.values()
                        .stream()
                        .mapToInt(Integer::intValue)
                        .sum();

        return new RewardResponse(
                entry.getKey(),
                monthlyRewards,
                totalRewards
        );
    }
}