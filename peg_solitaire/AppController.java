package peg_solitaire;

public class AppController {

    GameWindow gameWindow;
    
    public AppController(GameWindow gameWindow) {
        this.gameWindow = gameWindow;
    }

    public void closeApp(){
        GameManager gameManager = gameWindow.gameManager;

        if(gameManager.gameState == GameState.RUNNING)
            gameManager.serializer.saveState(gameWindow.gameManager);
        System.exit(0);
    }

    public void makePopupWindow(PopupWindowType pwt){
        new PopupTextWindow(pwt);
    }
}
