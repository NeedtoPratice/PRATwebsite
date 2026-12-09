package space.needtopratice.words;

public class SummonWord extends Word {

	protected void onTrigger() {
		Action.mountAllDownStream(this);
		this.setCursor("default");
	}

	{
		setCursor("pointer");
	}

	public SummonWord(String text) {
		super(text);
	}

	public SummonWord(String text, int fontSize) {
		super(text, fontSize);
	}

	public SummonWord(String text, int fontSize, double x, double y) {
		super(text, fontSize, x, y);
	}

	public SummonWord(String text, int fontSize, double x, double y, int rotation) {
		super(text, fontSize, x, y, rotation);
	}

}
