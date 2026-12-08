package space.needtopratice.words;

public class Action {
	public Action() {

	}

	public static void mountAllDownStream(Word word) {
		WordManager.findDownStream(word).forEach(WordManager::mount);
	}
}
