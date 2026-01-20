package cn.LuSenbao.domain.strategy.service.rule.chain.impl;

import cn.LuSenbao.domain.strategy.service.armory.IStrategyDispatch;
import cn.LuSenbao.domain.strategy.service.rule.chain.AbstractLogicChain;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * @author LuSenbao
 * @description: 兜底责任链节点
 * @date 2026/1/17 16:29
 */
@Slf4j
@Component("default")
public class DefaultLogicChain extends AbstractLogicChain {

    @Resource
    private IStrategyDispatch strategyDispatch;



    @Override
    public Integer logic(String userId, Long strategyId) {
        //引入抽奖操作
        Integer awardId = strategyDispatch.getRandomAwardId(strategyId);
        log.info("抽奖责任链-默认处理 userId:{}, strategyId:{}, ruleModel:{},awardId:{}", userId, strategyId,ruleModel(),awardId);
        return awardId;
    }

    @Override
    protected String ruleModel() {
        return "default";
    }
}
