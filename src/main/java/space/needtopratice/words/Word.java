package space.needtopratice.words;

import org.teavm.jso.dom.html.HTMLElement;
import org.teavm.jso.dom.html.HTMLDocument;

abstract public class Word {
	private String text;
	private int fontSize;

	private String color = "hsl(" + (int) (Math.random() * 360) + ", 75%, 65%)";
	private static final HTMLDocument document = HTMLDocument.current();
	private final HTMLElement element = document.createElement("span");

	protected abstract void clickEvent();

	protected abstract void hoverEvent();

	public Word(String text) {
		this(text, 16);
	}

	public Word(String text, int fontSize) {
		this.text = text;
		this.fontSize = fontSize;

		element.setTextContent(this.text);
		element.getStyle().setProperty("font-size", this.fontSize + "px");
		element.getStyle().setProperty("color", color);
	}

	public void setText(String text) {
		this.text = text;
		element.setTextContent(this.text);
	}

	public void setFontSize(int fontSize) {
		this.fontSize = fontSize;
		element.getStyle().setProperty("font-size", this.fontSize + "px");
	}

	public void setColor(String color) {
		this.color = color;
		element.getStyle().setProperty("color", this.color);
	}

	public void showWord(HTMLElement container) {
		container.appendChild(element);
	}
}
