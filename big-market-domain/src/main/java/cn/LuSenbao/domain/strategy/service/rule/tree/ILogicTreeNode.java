package cn.LuSenbao.domain.strategy.service.rule.tree;

import cn.LuSenbao.domain.strategy.service.rule.tree.factor.DefaultTreeFactor;

/**
 * @author LuSenbao
 * @description:规则树接口
 * @date 2026/3/18 15:34
 */
public interface ILogicTreeNode {

    DefaultTreeFactor.TreeActionEntity logic(String userId, Long strategyId, Integer awardId);

}
