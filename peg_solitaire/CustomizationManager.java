package peg_solitaire;

import java.awt.Color;

import javax.swing.JColorChooser;

public class CustomizationManager {
    GameWindow gameWindow;
    BoardView boardView;

    public CustomizationManager(GameWindow gameWindow) {
        this.gameWindow = gameWindow;
        this.boardView = gameWindow.boardView;
    }

    public void choosePegColor(Color color){
        if(color == null)
            PegView.setColor(PegView.defaultColor);
        else
            PegView.setColor(color);

        boardView.repaint();
    }

    public void choosePegOutlineColor(boolean reset){
        Color c = reset ? PegView.defaultOutlineColor : colorPicker(PegView.currentColor);

        if(c != null){
            PegView.setOutlineColor(c);
            boardView.repaint();
        }
    }

    public void chooseBackgroundColor(boolean reset){
        Color c = reset ? BoardView.defaultColor : colorPicker(BoardView.currentColor);

        if(c != null){
            BoardView.setColor(c);  
            boardView.repaint();
        }
    }

    public void resetColors(){
        choosePegColor(null);
        choosePegOutlineColor(true);
        chooseBackgroundColor(true);
    }

    private Color colorPicker(Color curr){
        return JColorChooser.showDialog(gameWindow, "Choose Color", curr);
    }
  
}
