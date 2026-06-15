package controller;


import dto.RewardResponse;

import java.util.List;

@RestController
@RequestMapping("/api/rewards")
public class RewardController {

    private final RewardService rewardService;

    public RewardController(RewardService rewardService)
    {
        this.rewardService=rewardService;
    }



        @GetMapping
        public ResponseEntity<List<RewardResponse>> getRewards()
    {
        return ResponseEntity.ok(rewardService.getRewards());

    }

}
