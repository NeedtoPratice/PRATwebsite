package space.needtopratice.words;

public class NormalWord extends Word {

	protected void onClick() {

	}

	protected void onHover(boolean hovering) {

	}

	public NormalWord(String text) {
		super(text);
	}

	public NormalWord(String text, int fontSize) {
		super(text, fontSize);
	}

	public NormalWord(String text, int fontSize, double x, double y) {
		super(text, fontSize, x, y, 0);
	}

	public NormalWord(String text, int fontSize, double x, double y, int rotation) {
		super(text, fontSize, x, y, rotation);
	}
}
