package nokunami.floral_warfare.common.entity;

public class ActionProperties {
//    private final int animDelay;
//    private final boolean actionState;
//    private final boolean repeatAnimation;
//    private final int minAtkSpeed;
//    private final int maxAtkSpeed;
//    private final int defaultActTick;
        private int animDelay = 0;
        private boolean actionState = false;
        private boolean repeatAnimation = true;
        private int minAtkSpeed = 28;
        private int maxAtkSpeed = 32;
        private int actInterval = 0;
        private int defaultActTick = 32;

//    public ActionProperties(builder build) {
//        animDelay = build.animDelay;
//        actionState = build.stopIdleAnimation;
//        repeatAnimation = build.repeatAnimation;
//        minAtkSpeed = build.minAtkSpeed;
//        maxAtkSpeed = build.maxAtkSpeed;
//        defaultActTick = build.defaultActTick;
//    }

    public ActionProperties() {
    }

    public int animDelay() { return animDelay; }
    public boolean actionState() { return actionState; }
    public boolean repeatAnim() { return repeatAnimation; }
    public int getMinActSpeed() { return minAtkSpeed; }
    public int getMaxActSpeed() { return maxAtkSpeed; }
    public int getActInterval() { return actInterval; }
    public int getDefaultActTick() { return defaultActTick; }


        /**
         * <p>When should the animation play in ticks..<p/>
         */
        public ActionProperties animDelay(int tick) {
            animDelay = tick;
            return this;
        }

        /**
         * <p>Sets the Act Status whilest performing action, useful for animations and texture swaping.<p/>
         */
        public ActionProperties actStatus(boolean config) {
            actionState = config;
            return this;
        }

        /**
         * <p>Whether to repeat the attack animation or not, only applies to burst attacks.<p/>
         */
        public ActionProperties repeat(boolean repeat) {
            repeatAnimation = repeat;
            return this;
        }

        /**
         * @param defaultDelay Sets the default action delay.
         * @param min Sets the minimum action delay.
         * @param max Sets the maximum action delay.
         */
        public ActionProperties actionDelay(int defaultDelay, int min, int max) {
            minAtkSpeed = min;
            maxAtkSpeed = max;
            defaultActTick = defaultDelay;
            return this;
        }

        /**
         * @param defaultDelay Sets the default action delay.
         * @param delay Sets the minimum and maximum action delay.
         */
        public ActionProperties actionDelay(int defaultDelay, int delay) {
            return actionDelay(defaultDelay, delay, defaultDelay);
        }

        /**
         * @param delay Sets the minimum, maximum and default action delay.
         */
        public ActionProperties actionDelay(int delay) {
            return actionDelay(delay, delay);
        }

        /**
         * @param delay Sets the minimum, maximum and default action delay.
         */
        public ActionProperties actInterval(int delay) {
            actInterval = delay;
            return this;
        }

//    public static class builder {
//        private int animDelay = 0;
//        private boolean stopIdleAnimation = false;
//        private boolean repeatAnimation = true;
//        private int minAtkSpeed = 28;
//        private int maxAtkSpeed = 32;
//        private int defaultActTick = 32;
//
//        /**
//         * <p>When should the animation play in ticks..<p/>
//         */
//        public builder animDelay(int tick) {
//            animDelay = tick;
//            return this;
//        }
//
//        /**
//         * <p>Sets the Act Status whilest performing action, useful for animations and texture swaping.<p/>
//         */
//        public builder actStatus(boolean config) {
//            stopIdleAnimation = config;
//            return this;
//        }
//
//        /**
//         * <p>Whether to repeat the attack animation or not, only applies to burst attacks.<p/>
//         */
//        public builder repeat(boolean repeat) {
//            repeatAnimation = repeat;
//            return this;
//        }
//
//        /**
//         * @param defaultDelay Sets the default action delay.
//         * @param min Sets the minimum action delay.
//         * @param max Sets the maximum action delay.
//         */
//        public builder actionDelay(int defaultDelay, int min, int max) {
//            minAtkSpeed = min;
//            maxAtkSpeed = max;
//            defaultActTick = defaultDelay;
//            return this;
//        }
//
//        /**
//         * @param defaultDelay Sets the default action delay.
//         * @param delay Sets the minimum and maximum action delay.
//         */
//        public builder actionDelay(int defaultDelay, int delay) {
//            minAtkSpeed = delay;
//            maxAtkSpeed = delay;
//            defaultActTick = defaultDelay;
//            return this;
//        }
//
//        /**
//         * @param delay Sets the minimum, maximum and default action delay.
//         */
//        public builder actionDelay(int delay) {
//            minAtkSpeed = delay;
//            maxAtkSpeed = delay;
//            defaultActTick = delay;
//            return this;
//        }
//    }
}
