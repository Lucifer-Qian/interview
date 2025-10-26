package com.demo.interview.utils;

import com.demo.interview.entity.dto.PlayerRankDto;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ZSetOperations;
import org.springframework.stereotype.Component;

import java.util.*;

/**
 * @Description: 类描述
 * @date: 2025/10/25 6:57
 * @author: Rocky Qian
 * @since JDK 1.8
 **/

@Component
public class RedisRankingUtil {

    // Redis 中存储排行榜的 key
    private static final String LEADERBOARD_KEY = "leaderboard";
    private static final String TIMESTAMP_KEY = "timestamp";


    private RedisTemplate<String, String> redisTemplate;

    @Autowired
    public void setRedisTemplate(RedisTemplate<String, String> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }


    /***
     *
     * @Description 删缓存
     * @Author Rocky Qian
     * @Date 5:22 2025/10/26
     * @Param [playerId]
     * @return void
     **/
    public void removePlayerFromCache(String playerId) {
        // 删除玩家在 ZSet 中的分数
        redisTemplate.opsForZSet().remove(LEADERBOARD_KEY, playerId);

        // 删除玩家在 Hash 中的时间戳
        redisTemplate.opsForHash().delete(TIMESTAMP_KEY, playerId);
    }




    /***
     *
     * @Description 更新玩家积分
     * @Author Rocky Qian
     * @Date 2:48 2025/10/26
     * @Param [playerId, score]
     * @return void
     **/
    public void updatePlayerScore(String playerId, Long score) {
        // 使用负数的分数来保证分数从高到低排序
        Long timestamp = System.currentTimeMillis(); // 作为时间戳，用于确定顺序
        long finalScore = -score; // 用负数分数确保从高到低排序

        // 在玩家分数相同的情况下，timestamp作为时间顺序来决定顺序
        redisTemplate.opsForZSet().add(LEADERBOARD_KEY, playerId, finalScore);
        // 将时间戳添加到 Hash 中（playerId -> timestamp）
        redisTemplate.opsForHash().put(TIMESTAMP_KEY, playerId, String.valueOf(timestamp));
    }


    /***
     *
     * @Description 查询玩家当前排名
     * @Author Rocky Qian
     * @Date 2:48 2025/10/26
     * @Param [playerId]
     * @return java.lang.Long
     **/
    public Long getPlayerRank(String playerId) {
        Long rank = redisTemplate.opsForZSet().rank(LEADERBOARD_KEY, playerId);
        // 返回 1-based 排名
        return (rank == null) ? null : rank + 1;
    }

    /***
     *
     * @Description 获取前 N 名玩家的分数和排名
     * @Author Rocky Qian
     * @Date 2:48 2025/10/26
     * @Param [topN]
     * @return java.util.Set<org.springframework.data.redis.core.ZSetOperations.TypedTuple < java.lang.String>>
     **/
    public Set<ZSetOperations.TypedTuple<String>> getTopN(int topN) {
        return redisTemplate.opsForZSet().rangeWithScores(LEADERBOARD_KEY, 0, topN - 1);
    }

    /***
     *
     * @Description 获取玩家周边排名
     * @Author Rocky Qian
     * @Date 2:50 2025/10/26
     * @Param [playerId, range]
     * @return java.util.Set<org.springframework.data.redis.core.ZSetOperations.TypedTuple < java.lang.String>>
     **/
    public Set<ZSetOperations.TypedTuple<String>> getPlayerRankRange(String playerId, int range) {
        // 获取玩家当前的排名（0-based）
        Long rank = redisTemplate.opsForZSet().rank(LEADERBOARD_KEY, playerId);
        // 玩家不存在
        if (rank == null) {
            return null;
        }
        // 计算查询范围：上、下各 range/2 名（向上取整）
        long halfRange = (range / 2);
        // 查询开始的位置，避免负数
        long start = Math.max(0, rank - halfRange);
        // 查询结束的位置
        long end = rank + halfRange;

        // 查询该范围内的所有玩家及其分数
        return redisTemplate.opsForZSet().rangeWithScores(LEADERBOARD_KEY, start, end);
    }


    /***
     *
     * @Description 排序和信息匹配
     * @Author Rocky Qian
     * @Date 5:01 2025/10/26
     * @Param [range]
     * @return java.util.List<com.demo.interview.entity.dto.PlayerRankDto>
     **/
    public List<PlayerRankDto> getPlayerSort(Set<ZSetOperations.TypedTuple<String>> range) {
        // 转换为 List<PlayerRankDto>
        List<PlayerRankDto> playerRankDtos = new ArrayList<>();
        for (ZSetOperations.TypedTuple<String> tuple : range) {
            String playerId = tuple.getValue();
            // 取负数恢复原始分数
            String scoreStr = tuple.getScore() + "";
            if (StringUtils.isNoneBlank(scoreStr) && playerId != null && StringUtils.isNoneBlank(playerId)) {
                Long score = Long.valueOf(scoreStr);
                String timestampStr = (String) redisTemplate.opsForHash().get(TIMESTAMP_KEY, playerId);
                Long timestamp = (timestampStr != null) ? Long.parseLong(timestampStr) : 0L;
                // 创建 PlayerRankDto 对象并添加到列表
                PlayerRankDto playerRankDto = new PlayerRankDto(playerId, score, timestamp);
                playerRankDtos.add(playerRankDto);
            }
        }

        // 进一步排序：如果玩家分数相同，按时间戳排序
        playerRankDtos.sort(Comparator.comparing(PlayerRankDto::getTimestamp, Comparator.reverseOrder()));

        return playerRankDtos;
    }
}
