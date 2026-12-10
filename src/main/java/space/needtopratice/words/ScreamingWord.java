package space.needtopratice.words;

public class ScreamingWord extends DisappearingWord {
	@Override
	protected void onTrigger() {
		super.setRotation(super.getRotation() + (int) (Math.random() * 20) + 260);
		super.setFontSize(super.getFontSize() + 8);
	}

	public ScreamingWord(String text) {
		super(text);
	}

	public ScreamingWord(String text, int fontSize) {
		super(text, fontSize);
	}

	public ScreamingWord(String text, int fontSize, double x, double y) {
		super(text, fontSize, x, y);
	}

	public ScreamingWord(String text, int fontSize, double x, double y, int rotation) {
		super(text, fontSize, x, y, rotation);
	}
}
