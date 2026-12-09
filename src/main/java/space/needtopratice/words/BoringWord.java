package space.needtopratice.words;

public class BoringWord extends Word {

	protected void onTrigger() {
	}

	public BoringWord(String text) {
		super(text);
	}

	public BoringWord(String text, int fontSize) {
		super(text, fontSize);
	}

	public BoringWord(String text, int fontSize, double x, double y) {
		super(text, fontSize, x, y);
	}

	public BoringWord(String text, int fontSize, double x, double y, int rotation) {
		super(text, fontSize, x, y, rotation);
	}
}
