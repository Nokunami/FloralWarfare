package nokunami.floral_warfare.client.model;

import net.minecraft.util.Mth;

public class ModelMaths {

    public static class idleFloats {
        float ageInTick;

        public idleFloats(float ageInTick) {
            this.ageInTick = ageInTick;
        }


        public float cos(float f) { return Mth.cos(f); }
        public float cos(float f, float multi) { return Mth.cos(f) * multi; }

        public float limitCos(float f, float multi, float limit) { return limit + Math.min(f, cos(f, multi)); }

//        float c11 = limit + Math.min(limit2, c1);
//        float c1p = Mth.cos(f + (float) Math.PI) * v;
//        float c11p = limit + Math.min(limit2, c1p);
    }
}
