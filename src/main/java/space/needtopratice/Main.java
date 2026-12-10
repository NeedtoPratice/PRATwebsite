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

		// Intro
		TransformWord welcome = new TransformWord("Welcome", 12, 0.0, -15.0);
		welcome.setTrigger(Trigger.MOUSEENTER);
		welcome.mount(centerContainer);

		BoringWord well = new BoringWord("WELL,", 12, -12, -15);
		BoringWord come = new BoringWord("KOME", 12, 12, -15);

		WordLink wellcome = new WordLink();

		wellcome.addUpStream(welcome);
		wellcome.addDownStream(well);
		wellcome.addDownStream(come);

		Word previous = welcome;

		String[] subwelcome = { "to", "the", "website", "of", "???" };

		URLWord to = new URLWord(subwelcome[0], 6);
		to.setURL("https://en.wikipedia.org/wiki/TO");

		URLWord the = new URLWord(subwelcome[1], 6);
		the.setURL("https://dictionary.cambridge.org/dictionary/english/the");

		URLWord website = new URLWord(subwelcome[2], 6);
		website.setURL("https://needtopratice.space");

		BoringWord of = new BoringWord(subwelcome[3], 6);

		TransformWord question = new TransformWord("???", 8);

		SummonWord prat = new SummonWord("NeedtoPratice");
		prat.setFontSize(10);

		Word[] subwelcomewords = { to, the, website, of, question };

		for (int i = 0; i < subwelcome.length; i++) {
			double prex = previous.getX();
			double prey = previous.getY();

			int index = i;

			Word current = subwelcomewords[index];

			if (index == 0)
				current.setPosition(prex - 24, prey + 15);
			else if (index == subwelcome.length - 1) {
				current.setPosition(prex - 24, prey + 15);
				prat.setPosition(current.getPosition());
			} else
				current.setPosition(prex + 16, prey);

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
		URLWord github = new URLWord("Gayhub");
		github.setURL("https://www.github.com/NeedtoPratice");

		WordLink name = new WordLink();

		name.addUpStream(WordManager.find("???"));
		name.addDownStream(prat);

		WordLink web = new WordLink();
		web.addUpStream(prat);
		web.addDownStream(twitter1);
		web.addDownStream(twitter2);
		web.addDownStream(reddit);
		web.addDownStream(github);

		// After Intro
		Thread.sleep(1000);

		TransformWord donotclick = new TransformWord("DO NOT CLICK ME PLEASE");
		ScreamingWord nooooo = new ScreamingWord("NOOOOOOO", donotclick.getFontSize() + 8);
		DisappearingWord killed = new DisappearingWord("u just killed an innocent word");

		WordLink dont = new WordLink();
		dont.addUpStream(donotclick);
		dont.addDownStream(nooooo);
		dont.addDownStream(killed);

		if (!WordManager.isFree(donotclick.getPosition()))
			donotclick.setPosition(WordManager.findSpare());

		donotclick.mount(centerContainer);

		nooooo.setPosition(donotclick.getPosition());

		EnderWord here1 = new EnderWord("Here!", 5);
		here1.mount(centerContainer);

		// for (int i = 0; i < 20; i++) {
		// int index = i;
		//
		// Position pos = WordManager.findSpare();
		//
		// NormalWord test = new NormalWord("TEST" + index);
		//
		// test.setPosition(pos);
		// test.mount(centerContainer);
		// }
	}
}
