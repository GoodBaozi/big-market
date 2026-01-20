package cn.LuSenbao.domain.strategy.service.rule.filter.impl;

import cn.LuSenbao.domain.strategy.model.entity.RuleActionEntity;
import cn.LuSenbao.domain.strategy.model.entity.RuleMatterEntity;
import cn.LuSenbao.domain.strategy.model.valobj.RuleLogicCheckTypeVO;
import cn.LuSenbao.domain.strategy.repository.IStrategyRepository;
import cn.LuSenbao.domain.strategy.service.annotation.LogicStrategy;
import cn.LuSenbao.domain.strategy.service.rule.filter.ILogicFilter;
import cn.LuSenbao.domain.strategy.service.rule.filter.factory.DefaultLogicFactory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * @author LuSenbao
 * @description: 用户抽奖n次后对应奖品可解锁抽奖
 * @date 2026/1/6 13:50
 */
@Slf4j
@Component
@LogicStrategy(logicMode = DefaultLogicFactory.LogicModel.RULE_LOCK)
public class RuleLockLogicFilter implements ILogicFilter<RuleActionEntity.RaffleCenterEntity> {

    @Resource
    private IStrategyRepository repository;

    private Long userRaffleCount = 0L;

    /**
     * 判断当前用户抽奖次数符不符合规则值
     * @param ruleMatterEntity
     * @return
     */
    @Override
    public RuleActionEntity<RuleActionEntity.RaffleCenterEntity> filter(RuleMatterEntity ruleMatterEntity) {
        log.info("规则过滤-次数 userId:{} strategyId:{} ruleMode:{}",ruleMatterEntity.getUserId(),ruleMatterEntity.getStrategyId(),ruleMatterEntity.getRuleModel());

        String ruleValue = repository.queryStrategyRuleValue(ruleMatterEntity.getStrategyId(),ruleMatterEntity.getAwardId(),ruleMatterEntity.getRuleModel());
        long raffleCount = Long.parseLong(ruleValue);

        // 用户抽奖次数大于规则限定值，规则放行
        if (userRaffleCount >= raffleCount) {
            return RuleActionEntity.<RuleActionEntity.RaffleCenterEntity>builder()
                    .code(RuleLogicCheckTypeVO.ALLOW.getCode())
                    .info(RuleLogicCheckTypeVO.ALLOW.getInfo())
                    .build();
        }
        //todo 存在返回的ruleactionentity为NUll，找到原因
        // 用户抽奖次数小于规则限定值，规则拦截
        return RuleActionEntity.<RuleActionEntity.RaffleCenterEntity>builder()
                .code(RuleLogicCheckTypeVO.TAKE_OVER.getCode())
                .info(RuleLogicCheckTypeVO.TAKE_OVER.getInfo())
                .build();

    }
}
