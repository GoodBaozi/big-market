package cn.LuSenbao.domain.strategy.service.rule.tree.impl;

import cn.LuSenbao.domain.strategy.model.valobj.RuleLogicCheckTypeVO;
import cn.LuSenbao.domain.strategy.service.rule.tree.ILogicTreeNode;
import cn.LuSenbao.domain.strategy.service.rule.tree.factor.DefaultTreeFactor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * @author LuSenbao
 * @description: 次数锁节点
 * @date 2026/3/18 15:36
 */

@Slf4j
@Component("rule_lock")
public class RuleLockLogicTreeNode implements ILogicTreeNode {

    @Override
    //todo
    public DefaultTreeFactor.TreeActionEntity logic(String userId, Long strategyId, Integer awardId) {
        return DefaultTreeFactor.TreeActionEntity.builder()
                .ruleLogicCheckTypeVO(RuleLogicCheckTypeVO.ALLOW)
                .build();

    }
}
