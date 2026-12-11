package views;

import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;


public class PlayerView {
    private final String username;
    private final ImageView avatar;
    private final Pane hand;
    private final Pane backCards;

    public PlayerView(String username, ImageView avatar, Pane hand, Pane backCards) {
        this.username = username;
        this.avatar = avatar;
        this.hand = hand;
        this.backCards = backCards;
    }

    public String getUsername() {
        return username;
    }
    public ImageView getAvatar() {
        return avatar;
    }
    public Pane getHand() {
        return hand;
    }
    public Pane getBackCards() {
        return backCards;
    }
}
