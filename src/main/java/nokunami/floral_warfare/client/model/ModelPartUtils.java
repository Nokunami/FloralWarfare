package nokunami.floral_warfare.client.model;

import net.minecraft.client.model.geom.ModelPart;

public class ModelPartUtils {
    ModelPart modelPart;

    public static ModelPartUtils setPart(ModelPart part) {
        return new ModelPartUtils(part);
    }

    public static void setBone(ModelPart part) {
        new ModelPartUtils(part).bone();
    }

    public static void setBase(ModelPart part) {
        new ModelPartUtils(part).zero();
    }

    public ModelPartUtils(ModelPart part) {
        modelPart = part;
    }

    public void posRot(double pX, double pY, double pZ, double rX, double rY, double rZ) {
        modelPart.xScale = 1;
        modelPart.yScale = 1;
        modelPart.zScale = 1;
        modelPart.setPos((float) pX, (float) pY, (float) pZ);
        modelPart.setRotation((float) rX, (float) rY, (float) rZ);
    }

    public void pos(double pX, double pY, double pZ) {
        modelPart.xScale = 1;
        modelPart.yScale = 1;
        modelPart.zScale = 1;
        modelPart.setPos((float) pX, (float) pY, (float) pZ);
        modelPart.setRotation(0, 0, 0);
    }

    public void rot(double rX, double rY, double rZ) {
        modelPart.xScale = 1;
        modelPart.yScale = 1;
        modelPart.zScale = 1;
        modelPart.setPos(0, 0, 0);
        modelPart.setRotation((float) rX, (float) rY, (float) rZ);
    }

    public void bone() {
        modelPart.xScale = 1;
        modelPart.yScale = 1;
        modelPart.zScale = 1;
        modelPart.setPos(0, 24, 0);
        modelPart.setRotation(0, 0, 0);
    }

    public void zero() {
        modelPart.xScale = 1;
        modelPart.yScale = 1;
        modelPart.zScale = 1;
        modelPart.setPos(0, 0, 0);
        modelPart.setRotation(0, 0, 0);
    }
}
