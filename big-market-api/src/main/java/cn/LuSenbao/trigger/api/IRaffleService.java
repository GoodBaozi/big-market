package cn.LuSenbao.trigger.api;

import cn.LuSenbao.trigger.api.dto.RaffleAwardListRequestDTO;
import cn.LuSenbao.trigger.api.dto.RaffleAwardListResponseDTO;
import cn.LuSenbao.trigger.api.dto.RaffleRequestDTO;
import cn.LuSenbao.trigger.api.dto.RaffleResponseDTO;
import cn.LuSenbao.types.model.Response;

import java.util.List;

/**
 * @author LuSenbao
 * @description:抽奖服务接口
 * @date 2026/3/26 16:30
 */
public interface IRaffleService {

    /**
     * 策略装配接口
     *
     * @param strategyId
     * @return 装配结果
     */
    Response<Boolean> strategyArmory(Long strategyId);

    /**
     * 查询抽奖奖品列表配置
     * @param requestDTO 抽奖奖品列表查询请求参数
     * @return奖品列表数据
     */
    Response<List<RaffleAwardListResponseDTO>> queryRaffleAwardList(RaffleAwardListRequestDTO requestDTO);

    /**
     * 随机抽奖接口
     * @param requestDTO 请求参数
     * @return抽奖结果
     */
    Response<RaffleResponseDTO> randomRaffle(RaffleRequestDTO requestDTO);

}
