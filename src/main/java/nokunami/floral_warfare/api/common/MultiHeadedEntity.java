package nokunami.floral_warfare.api.common;

public interface MultiHeadedEntity {

    float getHeadXRot(int head);

    float getHeadYRot(int head);

    int getAltTarget(int pHead);

    void setAltTarget(int pTargetOffset, int pNewId);
}
