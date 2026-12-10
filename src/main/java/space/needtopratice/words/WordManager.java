package space.needtopratice.words;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.teavm.jso.dom.html.HTMLElement;

public class WordManager {

	private WordManager() {
	};

	private static final Map<String, Word> wordmap = new HashMap<>();
	private static final Set<WordLink> linkset = new HashSet<>();

	private static HTMLElement centerContainer;

	public static void init(HTMLElement container) {
		centerContainer = container;
	}

	public static void mount(Word word) {
		if (!isFree(word.getPosition()))
			word.setPosition(findSpare());
		word.mount(centerContainer);
	}

	public static void register(String id, Word word) {
		wordmap.put(id, word);
	}

	public static void register(WordLink link) {
		linkset.add(link);
	}

	public static Set<Word> findDownStream(Word word) {
		Set<Word> alldownstream = new HashSet<>();

		for (WordLink link : linkset) {
			alldownstream.addAll(link.getDownStream(word));
		}

		return alldownstream;
	}

	public static Word find(String id) {
		return wordmap.get(id);
	}

	public static Position findSpare() {
		for (int attempt = 0; attempt < 168; attempt++) {
			Position pos = new Position(Math.random() * 100 - 50, Math.random() * 100 - 50);
			if (isFree(pos))
				return pos;
		}
		return null;
	}

	public static boolean isFree(Position pos) {
		for (Word word : wordmap.values()) {
			if (!word.isMounted())
				continue;

			double dX = word.getFontSize() * word.getText().length() * 0.17;

			double dY = word.getFontSize() * 0.55 + word.getFontSize()
					* word.getText().length()
					* Math.abs(word.getRotation()) * 0.0048;
			if (Math.abs(pos.x() - word.getX()) < dX && Math.abs(pos.y() - word.getY()) < dY) {
				return false;
			}
		}
		return true;
	}
}
