package cn.LuSenbao.domain.strategy.service;

import cn.LuSenbao.domain.strategy.model.entity.StrategyAwardEntity;

import java.util.List;

/**
 * @author LuSenbao
 * @description: 策略奖品接口
 * @date 2026/3/26 19:31
 */
public interface IRaffleAward {

    /**
     * 根据策略ID查询抽奖奖品列表配置
     * @param strategyId
     * @return 奖品列表
     */
    List<StrategyAwardEntity> queryRaffleStrategyAwardList(Long strategyId);
}
