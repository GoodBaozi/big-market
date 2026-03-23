package cn.LuSenbao.domain.strategy.service.rule.chain;

import cn.LuSenbao.domain.strategy.service.rule.chain.factory.DefaultChainFactory;

/**
 * @author LuSenbao
 * @description: 责任链接口
 * @date 2026/1/17 15:02
 */
public interface ILogicChain extends ILogicChainArmory{
    /**
     * 责任链接口
     * @param userId 用户ID
     * @param strategyId 策略ID
     * @return 奖品ID
     */
    DefaultChainFactory.StrategyAwardVO logic(String userId, Long strategyId);



}
