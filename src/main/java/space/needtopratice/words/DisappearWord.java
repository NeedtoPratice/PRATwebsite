package space.needtopratice.words;

import org.teavm.jso.browser.Window;

public class DisappearWord extends Word {
	private String disappeartext;
	private int clickcount = 0;

	{
		setCursor("pointer");
	}

	protected void onClick() {
		clickcount++;
		if (disappeartext != null) {
			if (clickcount == 1) {
				setText(disappeartext);
				Window.setTimeout(() -> super.hideWord(), 2943);
			}
			setFontSize(this.getFontSize() + 10);
			setRotation(this.getRotation() + 480);
		} else {
			super.hideWord();
		}
	}

	protected void onHover(boolean hovering) {

	}

	public DisappearWord(String text) {
		super(text);
	}

	public DisappearWord(String text, int fontSize) {
		super(text, fontSize);
	}

	public DisappearWord(String text, int fontSize, double x, double y) {
		super(text, fontSize, x, y, 0);
	}

	public DisappearWord(String text, int fontSize, double x, double y, int rotation) {
		super(text, fontSize, x, y, rotation);
	}

	public void setDisappearText(String disappeartext) {
		this.disappeartext = disappeartext;
	}
}
