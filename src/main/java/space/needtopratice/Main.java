package space.needtopratice;

import org.teavm.jso.dom.html.HTMLDocument;
import org.teavm.jso.dom.html.HTMLElement;
import space.needtopratice.words.*;

public class Main {
	public static void main(String[] args) throws InterruptedException {

		HTMLDocument document = HTMLDocument.current();
		HTMLElement loading = document.getElementById("loading");
		loading.delete();

		HTMLElement centerContainer = document.createElement("div");
		HTMLElement body = document.getBody();
		body.appendChild(centerContainer);
		centerContainer.setId("centerContainer");

		NormalWord welcome = new NormalWord("Welcome", 16, 0.0, -15.0);
		welcome.showWord(centerContainer);

		NormalWord previous = welcome;

		String[] subwelcome = { "to", "the", "website", "of", "???" };
		NormalWord[] subwelcomewords = new NormalWord[subwelcome.length];

		for (int i = 0; i < subwelcome.length; i++) {
			double prex = previous.getX();
			double prey = previous.getY();

			int index = i;

			if (index == 0)
				subwelcomewords[index] = new NormalWord(subwelcome[index], 10, prex - 20, prey + 20);
			else if (index == subwelcomewords.length - 1)
				subwelcomewords[index] = new NormalWord(subwelcome[index], 16, prex - 20, prey + 20);
			else {
				subwelcomewords[index] = new NormalWord(subwelcome[index], 10, prex + 15, prey);
			}

			Thread.sleep(200);
			subwelcomewords[index].showWord(centerContainer);
			previous = subwelcomewords[index];

		}

		Thread.sleep(1000);

		DisappearWord donotclick = new DisappearWord("DO NOT CLICK ME PLEASE");
		donotclick.setDisappearText("NOOOOOOOOOOOOOOO");
		donotclick.showWord(centerContainer);
	}
}
