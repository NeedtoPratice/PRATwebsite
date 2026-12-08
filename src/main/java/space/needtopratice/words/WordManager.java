package space.needtopratice.words;

import java.util.HashMap;
import java.util.Map;

public class WordManager {

	private WordManager() {
	};

	private static final Map<String, Word> wordmap = new HashMap<>();

	public static void register(String id, Word word) {
		wordmap.put(id, word);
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
