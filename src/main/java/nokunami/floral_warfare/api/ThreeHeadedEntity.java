package nokunami.floral_warfare.api;

import nokunami.floral_warfare.common.entity.ai.control.TertiaryLookControl;

public interface ThreeHeadedEntity extends TwoHeadedEntity {

    TertiaryLookControl<?> getTertiaryLookControl();
}
