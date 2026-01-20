package cn.LuSenbao.domain.strategy.service.rule.filter;

import cn.LuSenbao.domain.strategy.model.entity.RuleActionEntity;
import cn.LuSenbao.domain.strategy.model.entity.RuleMatterEntity;

/**
 * @author LuSenbao
 * @description: 抽奖规则过滤接口
 * @date 2026/1/4 19:26
 */
public interface ILogicFilter<T extends RuleActionEntity.RaffleEntity> {

    RuleActionEntity<T> filter(RuleMatterEntity ruleMatterEntity);
}
