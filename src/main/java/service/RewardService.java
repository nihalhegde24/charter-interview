package service;

import dto.RewardResponse;
import java.util.List;

public interface RewardService {
    List<RewardResponse> getRewards();
}