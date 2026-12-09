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

		TransformWord welcome = new TransformWord("Welcome", 12, 0.0, -15.0);
		welcome.setTrigger(Trigger.MOUSEENTER);
		welcome.mount(centerContainer);

		BoringWord well = new BoringWord("WELL,");
		well.setFontSize(12);
		well.setPosition(-12, -15);
		BoringWord come = new BoringWord("KOME");
		come.setFontSize(12);
		come.setPosition(12, -15);

		WordLink wellcome = new WordLink();

		wellcome.addUpStream(welcome);
		wellcome.addDownStream(well);
		wellcome.addDownStream(come);

		TransformWord previous = welcome;

		String[] subwelcome = { "to", "the", "website", "of", "???" };

		for (int i = 0; i < subwelcome.length; i++) {
			TransformWord current;

			double prex = previous.getX();
			double prey = previous.getY();

			int index = i;
			if (index == 0)
				current = new TransformWord(subwelcome[index], 8, prex - 24, prey + 15);
			else if (index == subwelcome.length - 1)
				current = new TransformWord(subwelcome[index], 8, prex - 24, prey + 15);
			else {
				current = new TransformWord(subwelcome[index], 6, prex + 16, prey);
			}

			Thread.sleep(200);

			current.mount(centerContainer);

			previous = current;

		}

		URLWord twitter1 = new URLWord("One of the worst social platforms");
		twitter1.setURL("https://x.com/pratice_tokuren");
		URLWord twitter2 = new URLWord("Fuck you, Elon Musk");
		twitter2.setURL("https://x.com/needtopratice");
		URLWord reddit = new URLWord("\"Heart of the Internet\"");
		reddit.setURL("https://www.reddit.com/user/NeedtoPratice/");

		SummonWord prat = new SummonWord("NeedtoPratice");
		prat.setPosition(WordManager.find("???").getPosition());
		prat.setFontSize(10);

		WordLink name = new WordLink();

		name.addUpStream(WordManager.find("???"));
		name.addDownStream(prat);

		WordLink web = new WordLink();
		web.addUpStream(prat);
		web.addDownStream(twitter1);
		web.addDownStream(twitter2);
		web.addDownStream(reddit);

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
