package space.needtopratice.words;

import java.util.HashSet;
import java.util.Set;

public class WordLink {
	private final Set<Word> upstream = new HashSet<>();
	private final Set<Word> downstream = new HashSet<>();

	public WordLink() {
		WordManager.register(this);
	}

	// Currently only contains one word in upstream.
	public void addUpStream(Word word) {
		upstream.add(word);
	}

	public void addDownStream(Word word) {
		downstream.add(word);
	}

	public boolean isUpstream(Word word) {
		return upstream.contains(word);
	}

	public Set<Word> getDownStream(Word word) {
		if (this.isUpstream(word))
			return Set.copyOf(downstream);
		return Set.of();
	}
}
