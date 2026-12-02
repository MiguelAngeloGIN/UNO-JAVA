import javafx.scene.control.TextField;
import java.util.ArrayList;

public class Setup {

    public boolean isValid(int totalPlayers){
        return totalPlayers >= 2 && totalPlayers <= 10;
    }

    public Player createPlayer(String Name){
        return new Player(Name);
    }

    public ArrayList<Player> createPlayers(int totalPlayers){
        if (!isValid(totalPlayers)){
            throw new IllegalArgumentException("Total players must be between 2 and 10");
        }
        ArrayList<Player> players = new ArrayList<>();
        TextField name = new TextField();


        for (int i = 0; i < totalPlayers; i++){

            players.add(createPlayer(name.getText()));
        }
        return players;
    }
}
