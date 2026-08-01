package nokunami.floral_warfare.api.common.ai;

import nokunami.floral_warfare.common.entity.ActionConfig;

import java.util.List;

public interface IFWMultiAction extends IFWAction {

    float getActTick(int head);
    void setActTick(int head, float tick);

    void preAction(int head, double damage);
    void performAction(int head, double damage);
    void postActionTick(int head, double damage);

    List<ActionConfig> actConfigs();
}