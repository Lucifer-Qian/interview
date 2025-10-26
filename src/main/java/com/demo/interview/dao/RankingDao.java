package com.demo.interview.dao;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;


/**
 * @Description: 类描述
 * @date: 2025/10/23 19:18
 * @author: Rocky Qian
 * @since JDK 1.8
 **/

@Mapper
public interface RankingDao {

    /****
     *
     * @Description 更新玩家分数
     * @Author Rocky Qian
     * @Date 3:40 2025/10/24
     * @Param [playerId, ranking]
     * @return void
     **/
    void updateScore(@Param("playerId") Long userId, @Param("ranking") Long ranking);
}
