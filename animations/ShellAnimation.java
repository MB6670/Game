public class ShellAnimation implements Animation {

    private Universe current = new ShellUniverse();
    private boolean universeSwitched = false;
    private boolean animationComplete = false;

    public Universe getCurrentUniverse() {
        return current;
    }

    public Universe switchUniverse(Object event) {

        if (event.equals(MappedBackgroundUniverse.class.toString())) {
            current = new MappedBackgroundUniverse();
            universeSwitched = true;
        }

        return current;
    }

    public boolean getUniverseSwitched() {
        return universeSwitched;
    }

    public void acknowledgeUniverseSwitched() {
        universeSwitched = false;
    }

    public boolean isComplete() {
        return animationComplete;
    }

    public void setComplete(boolean complete) {
        animationComplete = complete;
    }

    public void update(AnimationFrame frame, long actual_delta_time) {
    }
}