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
		WordManager.init(centerContainer);

		SummonWord welcome = new SummonWord("Welcome", 16, 0.0, -15.0);
		welcome.mount(centerContainer);

		SummonWord previous = welcome;

		String[] subwelcome = { "to", "the", "website", "of", "???" };

		for (int i = 0; i < subwelcome.length; i++) {
			SummonWord current;

			double prex = previous.getX();
			double prey = previous.getY();

			int index = i;
			if (index == 0)
				current = new SummonWord(subwelcome[index], 10, prex - 30, prey + 20);
			else if (index == subwelcome.length - 1)
				current = new SummonWord(subwelcome[index], 16, prex - 30, prey + 20);
			else {
				current = new SummonWord(subwelcome[index], 10, prex + 20, prey);
			}

			Thread.sleep(200);

			current.mount(centerContainer);

			previous = current;

		}

		SummonWord prat = new SummonWord("NeedtoPratice");
		prat.setPosition(WordManager.find("???").getPosition());
		prat.setFontSize(10);

		WordLink name = new WordLink();

		name.addUpStream(WordManager.find("???"));
		name.addDownStream(prat);

		Thread.sleep(1000);

		DisappearWord donotclick = new DisappearWord("DO NOT CLICK ME PLEASE");
		donotclick.setDisappearText("NOOOOOOOOO");
		WordManager.register("DONTCLICK", donotclick);

		if (!WordManager.isFree(donotclick.getPosition()))
			donotclick.setPosition(WordManager.findSpare());

		donotclick.mount(centerContainer);

		// for (int i = 0; i < 20; i++) {
		// int index = i;
		//
		// Position pos = WordManager.findSpare();
		//
		// NormalWord test = new NormalWord("TEST" + index);
		// WordManager.register("test" + i, test);
		//
		// test.setPosition(pos);
		// test.mount(centerContainer);
		// }
	}
}
