package cn.LuSenbao.trigger.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author LuSenbao
 * @description: 抽奖奖品列表，应答对象
 * @date 2026/3/26 17:10
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RaffleAwardListResponseDTO {

    private Integer awardId;

    private String awardTitle;

    private String awardSubTitle;

    private Integer sort;

}
