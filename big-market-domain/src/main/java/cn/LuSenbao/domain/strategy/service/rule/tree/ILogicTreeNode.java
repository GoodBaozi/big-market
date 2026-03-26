package cn.LuSenbao.domain.strategy.service.rule.tree;

import cn.LuSenbao.domain.strategy.service.rule.tree.factor.DefaultTreeFactory;

/**
 * @author LuSenbao
 * @description:规则树接口
 * @date 2026/3/18 15:34
 */
public interface ILogicTreeNode {

    DefaultTreeFactory.TreeActionEntity logic(String userId, Long strategyId, Integer awardId, String ruleValue);

}
