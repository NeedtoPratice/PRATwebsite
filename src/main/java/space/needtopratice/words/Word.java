package space.needtopratice.words;

import org.teavm.jso.dom.html.HTMLElement;

import org.teavm.jso.dom.html.HTMLDocument;

abstract public class Word {
	// FIELDS

	private String text;
	private int fontSize;
	private String color = "hsl(" + (int) (Math.random() * 360) + ", 75%, 65%)";
	private static final HTMLDocument document = HTMLDocument.current();
	private HTMLElement element = null;
	private double x;
	private double y;
	private int rotation = 0;
	private String cursor = "default";

	protected abstract void onClick();

	protected abstract void onHover(boolean hovering);

	// CONSTRUCTORS

	public Word(String text) {
		this(text, 2);
	}

	public Word(String text, int fontSize) {
		this(text, fontSize, Math.random() * 90 - 45, Math.random() * 90 - 45);
	}

	public Word(String text, int fontSize, double x, double y) {
		this(text, fontSize, x, y, (int) (Math.random() * 20) - 10);
	}

	public Word(String text, int fontSize, double x, double y, int rotation) {
		this.text = text;
		this.fontSize = fontSize;
		this.x = x;
		this.y = y;
		this.rotation = rotation;
	}

	// INTERNAL METHODS

	private void updateElement() {
		if (element == null)
			return;
		// Do not nest Word elements: setTextContent() removes all child nodes.
		element.setTextContent(text);
		element.getStyle().setProperty("font-size", fontSize + "vmin");
		element.getStyle().setProperty("color", color);
		element.getStyle().setProperty("left", x + "vw");
		element.getStyle().setProperty("top", y + "vh");
		element.getStyle().setProperty("rotate", rotation + "deg");
		element.getStyle().setProperty("cursor", cursor);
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

	public void setPosition(double x, double y) {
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

	public void setRotation(int rotation) {
		this.rotation = rotation;
		this.updateElement();
	}

	public void setCursor(String cursor) {
		this.cursor = cursor;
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

	public int getRotation() {
		return rotation;
	}

	// MOUNT

	public void mount(HTMLElement container) {
		if (element != null)
			return;
		element = document.createElement("span");

		element.addEventListener("click", event -> onClick());

		element.addEventListener("mouseenter", event -> onHover(true));
		element.addEventListener("mouseleave", event -> onHover(false));

		updateElement();

		container.appendChild(element);
	}

	public void unmount() {
		if (element == null)
			return;
		element.delete();
		element = null;
	}
}
