package cn.LuSenbao.domain.strategy.model.entity;

import cn.LuSenbao.types.common.Constants;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.StringUtils;

/**
 * @author LuSenbao
 * @description: 策略实体对象
 * @date 2026/1/3 16:38
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class StrategyEntity {

    /**
     * 抽奖策略ID
     */
    private Long strategyId;
    /**
     * 抽奖策略描述
     */
    private String strategyDesc;

    /**
     * 抽奖规则模型
     */
    private String ruleModels;

    //按逗号隔开
    public String[] ruleModels() {
        if (StringUtils.isBlank(ruleModels)) {return null;}
        return ruleModels.split(Constants.SPLIT);
    }

    //获取rule_weight
    public String getRuleWeight(){
        String[] ruleModels = this.ruleModels();
        if (ruleModels == null) return null;
        for (String ruleModel : ruleModels) {
            if ("rule_weight".equals(ruleModel)) {return ruleModel;}
        }
        return null;
    }
}
