package com.demo.interview.service.impl;

import com.demo.interview.common.DataSource;
import com.demo.interview.dao.RankingDao;
import com.demo.interview.entity.dto.PlayerRankDto;
import com.demo.interview.service.RankingService;
import com.demo.interview.utils.RedisRankingUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.ZSetOperations;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

/**
 * @Description: 类描述
 * @date: 2025/10/23 16:40
 * @author: Rocky Qian
 * @since JDK 1.8
 **/
@Service
public class RankingServiceImpl implements RankingService {

    private RankingDao rankingDao;
    private RedisRankingUtil redisRankingUtil;

    @Autowired
    public void setRankingDao(RankingDao rankingDao, RedisRankingUtil redisRankingUtil) {
        this.rankingDao = rankingDao;
        this.redisRankingUtil = redisRankingUtil;
    }

    /***
     *
     * @Description 更新玩家分数
     * @Author Rocky Qian
     * @Date 19:13 2025/10/23
     * @Param [playerId, ranking]
     * @return void
     **/
    @DataSource("dataSource1")
    @Override
    public void updateScore(Long playerId, Long score) {
        //先删除缓存
        redisRankingUtil.removePlayerFromCache(playerId + "");
        //更新数据库
        rankingDao.updateScore(playerId, score);
        //更新缓存
        redisRankingUtil.updatePlayerScore(playerId + "", score);
    }

    /***
     *
     * @Description 获取玩家当前排名
     * @Author Rocky Qian
     * @Date 19:15 2025/10/23
     * @Param [playerId]
     * @return ava.lang.Long
     **/
    @DataSource("dataSource1")
    @Override
    public Long getPlayerRank(Long playerId) {
        return redisRankingUtil.getPlayerRank(playerId + "");
    }

    /***
     *
     * @Description 获取排行榜前N名
     * @Author Rocky Qian
     * @Date 5:29 2025/10/26
     * @Param [n, page, pageSize]
     * @return java.util.List<com.demo.interview.entity.dto.PlayerRankDto>
     **/
    @DataSource("dataSource1")
    @Override
    public List<PlayerRankDto> getTopN(Integer n, Integer page, Integer pageSize) {
        Set<ZSetOperations.TypedTuple<String>> topN = redisRankingUtil.getTopN(n);
        return redisRankingUtil.getPlayerSort(topN);
    }

    /***
     *
     * @Description 获取玩家周边排名
     * @Author Rocky Qian
     * @Date 5:31 2025/10/26
     * @Param [playerId, range, page, pageSize]
     * @return java.util.List<com.demo.interview.entity.dto.PlayerRankDto>
     **/
    @DataSource("dataSource1")
    @Override
    public List<PlayerRankDto> getPlayerRankRange(Long playerId, Integer range, Integer page, Integer pageSize) {
        Set<ZSetOperations.TypedTuple<String>> playerRankRange = redisRankingUtil.getPlayerRankRange(playerId + "", range);
        return redisRankingUtil.getPlayerSort(playerRankRange);
    }
}
