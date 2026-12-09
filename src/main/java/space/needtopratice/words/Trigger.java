package space.needtopratice.words;

public enum Trigger {
	CLICK("click"),
	MOUSEENTER("mouseenter"),
	MOUSELEAVE("mouseleave");

	private final String eventname;

	Trigger(String eventname) {
		this.eventname = eventname;
	}

	public String getEventName() {
		return eventname;
	}
}
