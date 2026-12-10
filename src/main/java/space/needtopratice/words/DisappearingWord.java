package space.needtopratice.words;

import org.teavm.jso.browser.Window;
import org.teavm.jso.dom.html.HTMLElement;

public class DisappearingWord extends Word {
	private int age = 2943;
	private int timerid;
	private long deathtime;

	@Override
	public void mount(HTMLElement container) {
		super.mount(container);

		deathtime = System.currentTimeMillis() + age;
		timerid = Window.setTimeout(() -> super.unmount(), age);
	}

	protected void onTrigger() {
		deathtime -= 1680;

		Window.clearTimeout(timerid);
		long remaining = Math.max(0, deathtime - System.currentTimeMillis());
		timerid = Window.setTimeout(() -> super.unmount(), remaining);
	}

	public void setAge(int age) {
		this.age = age;
	}

	public int getAge() {
		return age;
	}

	public DisappearingWord(String text) {
		super(text);
	}

	public DisappearingWord(String text, int fontSize) {
		super(text, fontSize);
	}

	public DisappearingWord(String text, int fontSize, double x, double y) {
		super(text, fontSize, x, y);
	}

	public DisappearingWord(String text, int fontSize, double x, double y, int rotation) {
		super(text, fontSize, x, y, rotation);
	}
}
