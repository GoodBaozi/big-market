package cn.LuSenbao.domain.strategy.service.rule.chain;

/**
 * @author LuSenbao
 * @description: 装配接口
 * @date 2026/1/20 14:43
 */
public interface ILogicChainArmory {

    ILogicChain appendNext(ILogicChain next);

    ILogicChain next();
}
