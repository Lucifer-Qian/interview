package com.demo.interview.entity.dto;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * @Description: 类描述
 * @date: 2025/10/23 18:22
 * @author: Rocky Qian
 * @since JDK 1.8
 **/
@Getter
@Setter
@EqualsAndHashCode
@ToString
public class PlayerRankDto {

    /**
     * playerId:用户id
     * playerName:用户名称
     * score:用户分数
     * rank:用户排名
     * timestamp:时间戳
     */
    private String playerId;
    private String playerName;
    private Long score;
    private Long rank;
    private Long timestamp;

    public PlayerRankDto(String playerId, Long score, Long rank) {
        this.playerId = playerId;
        this.score = score;
        this.rank = rank;
    }

}
