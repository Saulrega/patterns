package patterns.messaging.eventaggregator;

public class ButtonClickedEvent {
    private final String buttonId;

    public ButtonClickedEvent(String buttonId) {
        this.buttonId = buttonId;
    }

    public String getButtonId() {
        return buttonId;
    }
}
