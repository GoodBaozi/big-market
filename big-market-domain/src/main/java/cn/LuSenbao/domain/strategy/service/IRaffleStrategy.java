package cn.LuSenbao.domain.strategy.service;

import cn.LuSenbao.domain.strategy.model.entity.RaffleAwardEntity;
import cn.LuSenbao.domain.strategy.model.entity.RaffleFactorEntity;

/**
 * @description: 抽奖策略接口
 * @author LuSenbao
 * @date 2026/1/4 17:24
 */
public interface IRaffleStrategy {

    RaffleAwardEntity performRaffle(RaffleFactorEntity raffleFactorEntity);
}
