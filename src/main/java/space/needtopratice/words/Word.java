package space.needtopratice.words;

import org.teavm.jso.dom.html.HTMLElement;
import org.teavm.jso.dom.html.HTMLDocument;

abstract public class Word {
	// FIELDS

	private String text;
	private int fontSize;
	private String color = "hsl(" + (int) (Math.random() * 360) + ", 75%, 65%)";
	private static final HTMLDocument document = HTMLDocument.current();
	private final HTMLElement element = document.createElement("span");
	private double x;
	private double y;

	protected abstract void onClick();

	protected abstract void onHover(boolean hovering);

	// CONSTRUCTORS

	public Word(String text) {
		this(text, 16);
	}

	public Word(String text, int fontSize) {
		this(text, fontSize, Math.random() * 100 - 50, Math.random() * 100 - 50);
	}

	public Word(String text, int fontSize, double x, double y) {
		this.text = text;
		this.fontSize = fontSize;
		this.x = x;
		this.y = y;
		this.updateElement();

		element.addEventListener("click", event -> onClick());

		element.addEventListener("mouseenter", event -> onHover(true));
		element.addEventListener("mouseleave", event -> onHover(false));
	}

	// INTERNAL METHODS

	private void updateElement() {
		element.setTextContent(this.text);
		element.getStyle().setProperty("font-size", this.fontSize + "px");
		element.getStyle().setProperty("color", color);
		element.getStyle().setProperty("left", x + "vw");
		element.getStyle().setProperty("top", y + "vh");
	}

	// SETTERS

	public void setText(String text) {
		this.text = text;
		this.updateElement();
	}

	public void setFontSize(int fontSize) {
		this.fontSize = fontSize;
		this.updateElement();
	}

	public void setColor(String color) {
		this.color = color;
		this.updateElement();
	}

	public void setPostion(double x, double y) {
		this.x = x;
		this.y = y;
		this.updateElement();
	}

	public void setX(double x) {
		this.x = x;
		this.updateElement();
	}

	public void setY(double y) {
		this.y = y;
		this.updateElement();
	}

	// GETTERS

	public String getText() {
		return text;
	}

	public int getFontSize() {
		return fontSize;
	}

	public String getColor() {
		return color;
	}

	public double getX() {
		return x;
	}

	public double getY() {
		return y;
	}
	// VISIBALILLY

	public void showWord(HTMLElement container) {
		container.appendChild(element);
	}

	public void hideWord() {
		element.delete();
	}
}
