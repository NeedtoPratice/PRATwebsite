package space.needtopratice;

import org.teavm.jso.dom.html.HTMLDocument;
import org.teavm.jso.dom.html.HTMLElement;
import space.needtopratice.words.*;

public class Main {
	public static void main(String[] args) {
		HTMLDocument document = HTMLDocument.current();
		HTMLElement loading = document.getElementById("loading");
		loading.delete();

		HTMLElement centerContainer = document.createElement("div");
		HTMLElement body = document.getBody();
		body.appendChild(centerContainer);
		centerContainer.setId("centerContainer");

		NormalWord welcome = new NormalWord("Welcome", 128, 0.0, 0.0);
		welcome.showWord(centerContainer);

		DisappearWord donotclick = new DisappearWord("DO NOT CLICK ME PLEASE");
		donotclick.setDisappearText("NOOOOOOOOOOOOOOO");
		donotclick.showWord(centerContainer);
	}
}
