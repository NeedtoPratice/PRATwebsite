package space.needtopratice.words;

import org.teavm.jso.browser.Window;

public class URLWord extends Word {

	private String url;

	protected void onTrigger() {
		Window.current().open(url, "_blank", "noopener");
	}

	{
		setCursor("pointer");
	}

	public URLWord(String text) {
		super(text);
	}

	public URLWord(String text, int fontSize) {
		super(text, fontSize);
	}

	public URLWord(String text, int fontSize, double x, double y) {
		super(text, fontSize, x, y);
	}

	public URLWord(String text, int fontSize, double x, double y, int rotation) {
		super(text, fontSize, x, y, rotation);
	}

	public void setURL(String url) {
		this.url = url;
	}

}
