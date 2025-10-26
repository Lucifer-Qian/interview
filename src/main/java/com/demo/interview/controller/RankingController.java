package com.demo.interview.controller;

import com.demo.interview.common.ResponseCodeEnum;
import com.demo.interview.common.ResponseEntity;
import com.demo.interview.entity.dto.PlayerRankDto;
import com.demo.interview.service.RankingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Description: 排行榜controller
 * @date: 2025/10/23 16:32
 * @author: Rocky Qian
 * @since JDK 1.8
 **/
@RestController
@RequestMapping("/ranking")
public class RankingController {

    private RankingService rankingService;

    @Autowired
    public void setRankingService(RankingService rankingService) {
        this.rankingService = rankingService;
    }

    /***
     *
     * @Description 更新玩家分数
     * @Author Rocky Qian
     * @Date 4:35 2025/10/24
     * @Param [playerId, ranking]
     * @return com.demo.interview.common.ResponseEntity<java.lang.Void>
     **/
    @PutMapping("/updateScore/{playerId}/{ranking}")
    public ResponseEntity<Void> updateScore(@PathVariable("playerId") Long playerId, @PathVariable("ranking") Long ranking) {
        rankingService.updateScore(playerId, ranking);
        return new ResponseEntity<Void>(ResponseCodeEnum.SUCCESS.getCode(), ResponseCodeEnum.SUCCESS.getMessage());
    }

    /***
     *
     * @Description 获取玩家当前排名
     * @Author Rocky Qian
     * @Date 5:26 2025/10/26
     * @Param [playerId]
     * @return com.demo.interview.common.ResponseEntity<java.lang.Long>
     **/
    @GetMapping("/{playerId}")
    public ResponseEntity<Long> getPlayerRank(@PathVariable("playerId") Long playerId) {
        return new ResponseEntity<>(ResponseCodeEnum.SUCCESS.getCode(), ResponseCodeEnum.SUCCESS.getMessage(), rankingService.getPlayerRank(playerId));
    }

    /***
     *
     * @Description 获取排行榜前N名
     * @Author Rocky Qian
     * @Date 4:35 2025/10/24
     * @Param [n, page, pageSize]
     * @return com.demo.interview.common.ResponseEntity<com.demo.interview.entity.dto.PlayerRankDto>
     **/
    @GetMapping("/getTopN/{n}")
    public ResponseEntity<List<PlayerRankDto>> getTopN(@PathVariable("n") Integer n, @RequestParam("page") Integer page, @RequestParam("pageSize") Integer pageSize) {
        return new ResponseEntity<>(ResponseCodeEnum.SUCCESS.getCode(), ResponseCodeEnum.SUCCESS.getMessage(), rankingService.getTopN(n, page, pageSize));

    }

    /***
     *
     * @Description 获取玩家周边排名
     * @Author Rocky Qian
     * @Date 4:35 2025/10/24
     * @Param [playerId, range, page, pageSize]
     * @return com.demo.interview.common.ResponseEntity<com.demo.interview.entity.dto.PlayerRankDto>
     **/
    @GetMapping("/getPlayerRankRange/{playerId}")
    public ResponseEntity<List<PlayerRankDto>> getPlayerRankRange(@PathVariable("playerId") Long playerId, @RequestParam("range") Integer range, @RequestParam("page") Integer page, @RequestParam("pageSize") Integer pageSize) {
        return new ResponseEntity<>(ResponseCodeEnum.SUCCESS.getCode(), ResponseCodeEnum.SUCCESS.getMessage(), rankingService.getPlayerRankRange(playerId, range, page, pageSize));
    }

}
