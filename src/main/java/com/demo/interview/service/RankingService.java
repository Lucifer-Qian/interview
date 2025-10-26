package com.demo.interview.service;

import com.demo.interview.entity.dto.PlayerRankDto;

import java.util.List;


/**
 * @Description: 类描述
 * @date: 2025/10/23 16:39
 * @author: Rocky Qian
 * @since JDK 1.8
 **/
public interface RankingService {

    /***
     *
     * @Description 更新玩家分数
     * @Author Rocky Qian
     * @Date 19:16 2025/10/23
     * @Param [playerId, ranking]
     * @return void
     **/
    void updateScore(Long playerId, Long ranking);

    /***
     *
     * @Description 获取玩家当前排名
     * @Author Rocky Qian
     * @Date 5:26 2025/10/26
     * @Param [playerId]
     * @return java.lang.Long
     **/
    Long getPlayerRank(Long playerId);

    /***
     *
     * @Description 获取排行榜前N名
     * @Author Rocky Qian
     * @Date 5:31 2025/10/26
     * @Param [n, page, pageSize]
     * @return java.util.List<com.demo.interview.entity.dto.PlayerRankDto>
     **/
    List<PlayerRankDto> getTopN(Integer n, Integer page, Integer pageSize);

    /***
     *
     * @Description 获取玩家周边排名
     * @Author Rocky Qian
     * @Date 5:31 2025/10/26
     * @Param [playerId, range, page, pageSize]
     * @return java.util.List<com.demo.interview.entity.dto.PlayerRankDto>
     **/
    List<PlayerRankDto> getPlayerRankRange(Long playerId, Integer range, Integer page, Integer pageSize);
}
