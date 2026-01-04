package cn.LuSenbao.domain.strategy.service.armory;

/**
 * @author LuSenbao
 * @description: 策略抽奖的调度
 * @date 2025/12/31 15:08
 */
public interface IStrategyDispatch {
    /**
     * 获取抽奖策略装配的随机结果
     * @param strategyId
     * @return 抽奖结果
     */
    Integer getRandomAwardId(Long strategyId);

    Integer getRandomAwardId(Long strategyId, String ruleWeightValue);
}
