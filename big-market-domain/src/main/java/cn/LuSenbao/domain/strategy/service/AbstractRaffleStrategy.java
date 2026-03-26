package cn.LuSenbao.domain.strategy.service;

import cn.LuSenbao.domain.strategy.model.entity.RaffleAwardEntity;
import cn.LuSenbao.domain.strategy.model.entity.RaffleFactorEntity;
import cn.LuSenbao.domain.strategy.model.entity.RuleActionEntity;
import cn.LuSenbao.domain.strategy.model.valobj.RuleLogicCheckTypeVO;
import cn.LuSenbao.domain.strategy.model.valobj.StrategyAwardRuleModelVO;
import cn.LuSenbao.domain.strategy.repository.IStrategyRepository;
import cn.LuSenbao.domain.strategy.service.armory.IStrategyDispatch;
import cn.LuSenbao.domain.strategy.service.rule.chain.ILogicChain;
import cn.LuSenbao.domain.strategy.service.rule.chain.factory.DefaultChainFactory;
import cn.LuSenbao.domain.strategy.service.rule.tree.factor.DefaultTreeFactory;
import cn.LuSenbao.types.enums.ResponseCode;
import cn.LuSenbao.types.exception.AppException;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

/**
 * @author LuSenbao
 * @description: 抽奖策略抽象类 一般实现接口里面的方法
 * @date 2026/1/4 19:23
 */
@Slf4j
public abstract class AbstractRaffleStrategy implements IRaffleStrategy, IRaffleStock {

    //策略仓储服务 -> domain层像一个大厨，仓储曾提供米面粮油
    protected IStrategyRepository repository;
    //策略调度服务 -> 只负责抽奖处理，通过新增接口的方式，隔离职责，不需要使用方关心或者调用抽奖的初始化
    protected IStrategyDispatch strategyDispatch;

    protected DefaultChainFactory defaultChainFactory;

    protected DefaultTreeFactory defaultTreeFactory;

    public AbstractRaffleStrategy(IStrategyRepository repository, IStrategyDispatch strategyDispatch, DefaultChainFactory defaultChainFactory, DefaultTreeFactory defaultTreeFactory) {
        this.repository = repository;
        this.strategyDispatch = strategyDispatch;
        this.defaultChainFactory = defaultChainFactory;
        this.defaultTreeFactory = defaultTreeFactory;
    }

    @Override
    public RaffleAwardEntity performRaffle(RaffleFactorEntity raffleFactorEntity) {
        // 1.参数校验
        String userId = raffleFactorEntity.getUserId();
        Long strategyId = raffleFactorEntity.getStrategyId();
        if (strategyId == null|| StringUtils.isBlank(userId)) {
            throw new AppException(ResponseCode.ILLEGAL_PARAMETER.getCode(),ResponseCode.ILLEGAL_PARAMETER.getInfo());
        }
        //2.责任链抽奖计算【先拿到最初步的抽奖ID，之后需要根据ID处理抽奖】 黑名单、权重等非默认抽奖的直接返回抽奖结果
        DefaultChainFactory.StrategyAwardVO chainStrategyAwardVO = raffleLogicChain(userId, strategyId);

        log.info("抽奖策略计算-责任链 { } { } { }", userId, strategyId, chainStrategyAwardVO.getAwardId(),chainStrategyAwardVO.getLogicModel());
        if (!DefaultChainFactory.LogicModel.RULE_DEFAULT.getCode().equals(chainStrategyAwardVO.getLogicModel())) {
            return RaffleAwardEntity.builder()
                    .awardId(chainStrategyAwardVO.getAwardId())
                    .build();
        }

        //3.若抽奖是兜底抽奖，则需要过滤规则树【奖品ID，会根据抽奖次数判断、库存判断。兜底兜里返回的可获得奖品信息】
        DefaultTreeFactory.StrategyAwardVO treeStrategyAwardVO = raffleLogicTree(userId, strategyId, chainStrategyAwardVO.getAwardId());
        log.info("抽奖策略计算-规则树{ }{ }{ }", userId, strategyId, treeStrategyAwardVO.getAwardId());


//        //2.责任链抽奖
//        ILogicChain logicChain = defaultChainFactory.openLogicChain(strategyId);
//        Integer awardId = logicChain.logic(userId, strategyId);
//
//
//        //3. 查询奖品规则 抽奖中（拿到奖品ID时，过滤规则）、抽奖后（扣减完奖品库存后过滤，抽奖中拦截和无库存走兜底）
//        StrategyAwardRuleModelVO strategyAwardRuleModelVO = repository.queryStrategyAwardRuleModel(strategyId,awardId);
//
//        //4. 抽奖中 - 规则过滤
//        RuleActionEntity<RuleActionEntity.RaffleCenterEntity> ruleActionCenterEntity = this.doCheckRaffleCenterLogic(RaffleFactorEntity.builder()
//                .userId(userId)
//                .strategyId(strategyId)
//                .awardId(awardId)
//                .build(), strategyAwardRuleModelVO.raffleCenterRuleModelList());

        return RaffleAwardEntity.builder()
                .awardId(treeStrategyAwardVO.getAwardId())
                .awardConfig(treeStrategyAwardVO.getAwardRuleValue())
                .build();
    }

    /**
     * 抽奖计算，责任链抽象方法
     *
     * @param userId     用户ID
     * @param strategyId 策略ID
     * @return 奖品ID
     */
    public abstract DefaultChainFactory.StrategyAwardVO raffleLogicChain(String userId, Long strategyId);

    /**
     * 抽奖结果过滤，决策树抽象方法
     *
     * @param userId     用户ID
     * @param strategyId 策略ID
     * @param awardId    奖品ID
     * @return 过滤结果【奖品ID，会根据抽奖次数判断、库存判断、兜底兜里返回最终的可获得奖品信息】
     */
    public abstract DefaultTreeFactory.StrategyAwardVO raffleLogicTree(String userId, Long strategyId, Integer awardId);





//    protected abstract RuleActionEntity<RuleActionEntity.RaffleBeforeEntity> doCheckRaffleBeforeLogic(RaffleFactorEntity raffleFactorEntity, String ...logics);

//    protected abstract RuleActionEntity<RuleActionEntity.RaffleCenterEntity> doCheckRaffleCenterLogic(RaffleFactorEntity raffleFactorEntity, String ...logics);
}
