package space.needtopratice.words;

import org.teavm.jso.browser.Window;

public class DisappearWord extends Word {
	private String disappeartext;
	private int triggercount = 0;

	{
		setCursor("pointer");
	}

	protected void onTrigger() {
		triggercount++;
		if (disappeartext != null) {
			if (triggercount == 1) {
				setText(disappeartext);
				Window.setTimeout(() -> super.unmount(), 2943);
			}
			setFontSize(this.getFontSize() + 10);
			setRotation(this.getRotation() + 380);
		} else {
			super.unmount();
		}
	}

	public DisappearWord(String text) {
		super(text);
	}

	public DisappearWord(String text, int fontSize) {
		super(text, fontSize);
	}

	public DisappearWord(String text, int fontSize, double x, double y) {
		super(text, fontSize, x, y);
	}

	public DisappearWord(String text, int fontSize, double x, double y, int rotation) {
		super(text, fontSize, x, y, rotation);
	}

	public void setDisappearText(String disappeartext) {
		this.disappeartext = disappeartext;
	}
}
