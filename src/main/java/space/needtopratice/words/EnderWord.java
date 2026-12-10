package space.needtopratice.words;

public class EnderWord extends Word {
	void onTrigger() {
		super.unmount();
		super.setPosition();
		super.setColor();
		super.setRotation();
		WordManager.mount(this);
	}

	{
		super.setCursor("pointer");
	}

	public EnderWord(String text) {
		super(text);
	}

	public EnderWord(String text, int fontSize) {
		super(text, fontSize);
	}

	public EnderWord(String text, int fontSize, double x, double y) {
		super(text, fontSize, x, y);
	}

	public EnderWord(String text, int fontSize, double x, double y, int rotation) {
		super(text, fontSize, x, y, rotation);
	}
}
