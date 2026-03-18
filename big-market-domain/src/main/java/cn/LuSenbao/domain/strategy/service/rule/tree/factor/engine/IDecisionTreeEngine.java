package cn.LuSenbao.domain.strategy.service.rule.tree.factor.engine;

import cn.LuSenbao.domain.strategy.service.rule.tree.factor.DefaultTreeFactor;

/**
 * @author LuSenbao
 * @description: 规则树的组合接口
 * @date 2026/3/18 15:49
 */
public interface IDecisionTreeEngine {

    DefaultTreeFactor.StrategyAwardData process(String userId, Long strategyId, Integer awardId);


}
