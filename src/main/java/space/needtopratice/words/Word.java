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
	private Position pos;
	private int rotation;
	private String cursor = "default";
	private Trigger trigger = Trigger.CLICK;

	abstract void onTrigger();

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
		pos = new Position(x, y);
		this.rotation = rotation;
		WordManager.register(text, this);
	}

	// INTERNAL METHODS

	private void updateElement() {
		if (!isMounted())
			return;
		// Do not nest Word elements: setTextContent() removes all child nodes.
		element.setTextContent(text);
		element.getStyle().setProperty("font-size", fontSize + "vmin");
		element.getStyle().setProperty("color", color);
		element.getStyle().setProperty("left", pos.x() + "vw");
		element.getStyle().setProperty("top", pos.y() + "vh");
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

	public void setColor() {
		this.setColor("hsl(" + (int) (Math.random() * 360) + ", 75%, 65%)");
	}

	public void setColor(String color) {
		this.color = color;
		this.updateElement();
	}

	public void setPosition() {
		this.setPosition(Math.random() * 90 - 45, Math.random() * 90 - 45);
	}

	public void setPosition(Position pos) {
		this.pos = pos;
		this.updateElement();
	}

	public void setPosition(double x, double y) {
		this.setPosition(new Position(x, y));
	}

	public void setX(double x) {
		this.setPosition(x, pos.y());
	}

	public void setY(double y) {
		this.setPosition(pos.x(), y);
	}

	public void setRotation() {
		this.setRotation((int) (Math.random() * 20) - 10);
	}

	public void setRotation(int rotation) {
		this.rotation = rotation;
		this.updateElement();
	}

	public void setCursor(String cursor) {
		this.cursor = cursor;
		this.updateElement();
	}

	public void setTrigger(Trigger trigger) {
		this.trigger = trigger;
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

	public Position getPosition() {
		return pos;
	}

	public double getX() {
		return pos.x();
	}

	public double getY() {
		return pos.y();
	}

	public int getRotation() {
		return rotation;
	}

	public boolean isMounted() {
		return element != null;
	}
	// MOUNT

	public void mount(HTMLElement container) {
		if (isMounted())
			return;

		element = document.createElement("span");

		element.addEventListener(trigger.getEventName(), event -> onTrigger());

		updateElement();

		container.appendChild(element);
	}

	public void unmount() {
		if (!isMounted())
			return;
		element.delete();
		element = null;
	}
}
