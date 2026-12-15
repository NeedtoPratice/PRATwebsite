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
		if (!isFree(word, word.getPosition())) {
			Position fs = findSpare(word);
			if (fs != null)
				word.setPosition(fs);
			else
				return;
		}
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

	public static Position findSpare(Word word) {
		for (int attempt = 0; attempt < 168; attempt++) {
			Position pos = new Position(Math.random() * 100 - 50, Math.random() * 100 - 50);
			if (isFree(word, pos))
				return pos;
		}
		return null;
	}

	public static boolean overlap(Word word1, Word word2) {
		if (word1 == word2)
			return true;
		double heightfactor = 2;
		double xfactor = 0.155;
		double yfactor = 0.85;

		double angle2 = Math.toRadians(word2.getRotation());
		double width2 = word2.getFontSize() * word2.getText().length();
		double height2 = word2.getFontSize() / heightfactor;

		double x2 = Math.abs(width2 * Math.cos(angle2))
				+ Math.abs(height2 * Math.sin(angle2));

		double y2 = Math.abs(width2 * Math.sin(angle2))
				+ Math.abs(height2 * Math.cos(angle2));

		double angle1 = Math.toRadians(word1.getRotation());
		double width1 = word1.getFontSize() * word1.getText().length();
		double height1 = word1.getFontSize() / heightfactor;

		double x1 = Math.abs(width1 * Math.cos(angle1))
				+ Math.abs(height1 * Math.sin(angle1));

		double y1 = Math.abs(width1 * Math.sin(angle1))
				+ Math.abs(height1 * Math.cos(angle1));

		double dX = (x1 + x2) * xfactor;
		double dY = (y1 + y2) * yfactor;
		if (Math.abs(word1.getX() - word1.getX()) < dX && Math.abs(word2.getY() - word1.getY()) < dY) {

			double relativeAngle = angle2 - angle1;
			double rx2 = Math.abs(width2 * Math.cos(relativeAngle))
					+ Math.abs(height2 * Math.sin(relativeAngle));
			double ry2 = Math.abs(width2 * Math.sin(relativeAngle))
					+ Math.abs(height2 * Math.cos(relativeAngle));
			// Not done yet.
			return false;

		}
		return true;

	}

	public static boolean isFree(Word word, Position pos) {
		double heightfactor = 2;
		double xfactor = 0.155; // 0.155 if SAT is done.
		double yfactor = 0.55; // 0.85 if SAT is done.

		double angle2 = Math.toRadians(word.getRotation());
		double width2 = word.getFontSize() * word.getText().length();
		double height2 = word.getFontSize() / heightfactor;

		double x2 = Math.abs(width2 * Math.cos(angle2))
				+ Math.abs(height2 * Math.sin(angle2));

		double y2 = Math.abs(width2 * Math.sin(angle2))
				+ Math.abs(height2 * Math.cos(angle2));

		for (Word mountedword : wordmap.values()) {
			if (!mountedword.isMounted() || word == mountedword)
				continue;

			double angle1 = Math.toRadians(mountedword.getRotation());
			double width1 = mountedword.getFontSize() * mountedword.getText().length();
			double height1 = mountedword.getFontSize() / heightfactor;

			double x1 = Math.abs(width1 * Math.cos(angle1))
					+ Math.abs(height1 * Math.sin(angle1));

			double y1 = Math.abs(width1 * Math.sin(angle1))
					+ Math.abs(height1 * Math.cos(angle1));

			double dX = (x1 + x2) * xfactor;
			double dY = (y1 + y2) * yfactor;

			if (Math.abs(pos.x() - mountedword.getX()) < dX
					&& Math.abs(pos.y() - mountedword.getY()) < dY) {

				double relativeAngle = angle2 - angle1;
				double rx2 = Math.abs(width2 * Math.cos(relativeAngle))
						+ Math.abs(height2 * Math.sin(relativeAngle));

				double ry2 = Math.abs(width2 * Math.sin(relativeAngle))
						+ Math.abs(height2 * Math.cos(relativeAngle));

				// Under developing.
				return false;
			}
		}
		return true;
	}
}
