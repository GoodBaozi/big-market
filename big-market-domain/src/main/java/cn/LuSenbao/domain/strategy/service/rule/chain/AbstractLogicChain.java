package cn.LuSenbao.domain.strategy.service.rule.chain;

/**
 * @author LuSenbao
 * @description:
 * @date 2026/1/17 15:08
 */
public abstract class AbstractLogicChain implements ILogicChain{

    private ILogicChain next;

    @Override
    public ILogicChain appendNext(ILogicChain next) {
        this.next = next;
        return next;
    }

    @Override
    public ILogicChain next() {
        return next;
    }

    protected abstract String ruleModel();
}
