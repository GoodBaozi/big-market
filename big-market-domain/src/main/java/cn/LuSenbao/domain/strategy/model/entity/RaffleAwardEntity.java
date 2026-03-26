package cn.LuSenbao.domain.strategy.model.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author LuSenbao
 * @description: 抽奖奖品实体
 * @date 2026/1/4 17:44
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RaffleAwardEntity {

    /** 抽奖奖品ID - 内部流转使用*/
    private Integer awardId;

    /** 奖品配置信息 */
    private String awardConfig;

    /** 奖品顺序号*/
    private Integer sort;
}
