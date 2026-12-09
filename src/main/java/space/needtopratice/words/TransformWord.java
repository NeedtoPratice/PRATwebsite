package space.needtopratice.words;

public class TransformWord extends Word {
	protected void onClick() {
		Action.mountAllDownStream(this);
		this.unmount();
	}

	{
		setCursor("pointer");
	}

	protected void onHover(boolean hovering) {

	}

	public TransformWord(String text) {
		super(text);
	}

	public TransformWord(String text, int fontSize) {
		super(text, fontSize);
	}

	public TransformWord(String text, int fontSize, double x, double y) {
		super(text, fontSize, x, y);
	}

	public TransformWord(String text, int fontSize, double x, double y, int rotation) {
		super(text, fontSize, x, y, rotation);
	}
}
