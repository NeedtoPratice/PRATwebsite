package space.needtopratice;

import org.teavm.jso.dom.html.HTMLDocument;
import org.teavm.jso.dom.html.HTMLElement;

public class Main {
	public static void main(String[] args) {
		HTMLDocument document = HTMLDocument.current();
		HTMLElement loading = document.getElementById("loading");
		loading.delete();

		HTMLElement attempt = document.createElement("attempt");
		attempt.setTextContent("WOW U DISPLAYED AN ELEMENT WITH JAVA!!!");
		attempt.getStyle().setProperty("color", "white");
		document.getBody().appendChild(attempt);
	}
}
