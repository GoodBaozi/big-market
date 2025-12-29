package cn.LuSenbao.test.domain;

import cn.LuSenbao.domain.strategy.service.armory.IStrategyArmory;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;

/**
 * @author LuSenbao
 * @description:
 * @date 2025/12/29 14:14
 */
@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest

public class StrategyArmoryTest {

    @Resource
    private IStrategyArmory strategyArmory;

    @Test
    public void test_strategyArmory() {
        strategyArmory.assembleLotteryStrategy(100001L);
    }

    @Test
    public void test_getAssembleRandomVal(){
        log.info("测试结果：{} - 奖品ID值",strategyArmory.getRandomAwardId(100001L));
        log.info("测试结果：{} - 奖品ID值",strategyArmory.getRandomAwardId(100001L));
        log.info("测试结果：{} - 奖品ID值",strategyArmory.getRandomAwardId(100001L));
    }

}
