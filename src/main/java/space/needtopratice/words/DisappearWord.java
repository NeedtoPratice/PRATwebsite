package space.needtopratice.words;

import org.teavm.jso.browser.Window;

public class DisappearWord extends Word {
	private String disappeartext;

	protected void onClick() {
		if (disappeartext != null) {
			setText(disappeartext);
			setFontSize(this.getFontSize() + 10);
			Window.setTimeout(() -> super.hideWord(), 2000);
		} else {
			super.hideWord();
		}
	}

	protected void onHover(boolean hovering) {

	}

	public DisappearWord(String text, int fontSize, double x, double y) {
		super(text, fontSize, x, y);
	}

	public DisappearWord(String text, int fontSize) {
		super(text, fontSize);
	}

	public DisappearWord(String text) {
		super(text);
	}

	public void setDisappearText(String disappeartext) {
		this.disappeartext = disappeartext;
	}
}
