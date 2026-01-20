package cn.LuSenbao.domain.strategy.model.valobj;

import cn.LuSenbao.domain.strategy.service.rule.filter.factory.DefaultLogicFactory;
import cn.LuSenbao.types.common.Constants;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

/**
 * @author LuSenbao
 * @description:抽奖策略规则规则值对象：值对象，没有唯一ID，仅限于从数据库查询对象
 * @date 2026/1/6 15:35
 */
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class StrategyAwardRuleModelVO {
    private String ruleModels;

    public String[] raffleCenterRuleModelList(){
        List<String> ruleModelList = new ArrayList<>();
        String[] ruleModelValues = ruleModels.split(Constants.SPLIT);
        for (String ruleModelValue : ruleModelValues) {
            if(DefaultLogicFactory.LogicModel.isCenter(ruleModelValue)){
                ruleModelList.add(ruleModelValue);
            }
        }
        return ruleModelList.toArray(new String[0]);

    }
}
