
public class MappedBackgroundAnimation implements Animation {

	private Universe current = new ShellUniverse();
	private boolean universeSwitched = false;
	private boolean animationComplete = false;

	public Universe switchUniverse(Object event) {

		if (current instanceof ShellUniverse) {
			current = new MappedBackgroundUniverse();
			universeSwitched = true;
		}

		return current;
	}

	public Universe getCurrentUniverse() {
		return current;
	}

	@Override
	public boolean getUniverseSwitched() {
		return universeSwitched;
	}

	@Override
	public void acknowledgeUniverseSwitched() {
		universeSwitched = false;
	}

	@Override
	public boolean isComplete() {
		return animationComplete;
	}

	@Override
	public void setComplete(boolean complete) {
		animationComplete = complete;
	}

	@Override
	public void update(AnimationFrame frame, long actual_delta_time) {
		current.update(this, actual_delta_time);
	}
}
