package cn.LuSenbao.domain.strategy.service.rule.tree.factor;

import cn.LuSenbao.domain.strategy.model.valobj.RuleLogicCheckTypeVO;
import cn.LuSenbao.domain.strategy.model.valobj.RuleTreeVO;
import cn.LuSenbao.domain.strategy.service.rule.tree.ILogicTreeNode;
import cn.LuSenbao.domain.strategy.service.rule.tree.factor.engine.IDecisionTreeEngine;
import cn.LuSenbao.domain.strategy.service.rule.tree.factor.engine.impl.DecisionTreeEngine;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.checkerframework.checker.units.qual.N;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * @author LuSenbao
 * @description: 规则树工厂
 * @date 2026/3/18 15:46
 */
@Service
public class DefaultTreeFactor {

    private final Map<String, ILogicTreeNode> logicTreeNodeGroup;

    public DefaultTreeFactor(Map<String, ILogicTreeNode> logicTreeNodeGroup) {
        this.logicTreeNodeGroup = logicTreeNodeGroup;
    }

    public IDecisionTreeEngine openlogicTree(RuleTreeVO ruleTreeVO){
        return new DecisionTreeEngine(logicTreeNodeGroup, ruleTreeVO);
    }


    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class TreeActionEntity{
        private RuleLogicCheckTypeVO ruleLogicCheckTypeVO;
        private StrategyAwardData strategyAwardData;
    }

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class StrategyAwardData{
        /** 抽奖奖品ID - 内部流转使用*/
        private Integer awardId;

        /** 抽奖奖品规则 */
        private String awardRuleValue;
    }
}
