package peg_solitaire;

enum GameState{
    INACTIVE,
    RUNNING,
    WON,
    LOST,
    RESETED
}

public class GameManager {
    GameState gameState;
    MouseMovementHandler mouseMovementHandler;
    KeyboardMovementHandler keyboardMovementHandler;
    Serializer serializer;
    GameWindow gameWindow;
    GameMenu menu;
    BoardView boardView;
    Board board;

    GameManager(GameWindow gameWindow){
        gameState = GameState.INACTIVE;
        mouseMovementHandler = new MouseMovementHandler(this);
        keyboardMovementHandler = new KeyboardMovementHandler(this);
        serializer = Serializer.getInstance();

        this.gameWindow = gameWindow;
        menu = gameWindow.menu;
    }

    public void assignBoard(GameWindow gameWindow){
        boardView = gameWindow.boardView;
        board = boardView.board;
    }

    //Game Logic

    public void startGame(){
        if(gameState != GameState.RESETED){
            board.reset();
        }

        if(gameState != GameState.INACTIVE){
            gameState = GameState.INACTIVE;
        }

        gameState = GameState.RUNNING;
        menu.newGameQuick.setText("Quickstart New Game");
        gameWindow.menu.enablables.forEach(e -> e.setEnabled(true));
        gameWindow.menu.disablables.forEach(d -> d.setEnabled(false));
        menu.recoverGame.setEnabled(false);
        updateGame();
    }

    public void updateGame(){
        if(checkEndConditions()){
            endGame();
            return;
        }

        //consolePrint();

        gameWindow.gameStateProvider.setText("Remaining pegs: " + board.pegCount);
    }

    private boolean checkEndConditions(){
        for(int x = 0; x < 7; x++){
            for(int y = 0; y < 7; y++){
                if(board.pegs[x][y].state == PegState.PEG){
                    if( (x >= 2 && board.pegs[x-1][y].state == PegState.PEG && board.pegs[x-2][y].state == PegState.HOLE ) ||
                        (x <= 4 && board.pegs[x+1][y].state == PegState.PEG && board.pegs[x+2][y].state == PegState.HOLE ) ||
                        (y >= 2 && board.pegs[x][y-1].state == PegState.PEG && board.pegs[x][y-2].state == PegState.HOLE ) ||
                        (y <= 4 && board.pegs[x][y+1].state == PegState.PEG && board.pegs[x][y+2].state == PegState.HOLE )
                    ) {
                        return false;
                    }
                }
            }
        }

        if(board.pegCount == 1 && board.pegs[3][3].state == PegState.PEG){
            gameState = GameState.WON;
        } else gameState = GameState.LOST;
        return true;
    }

    private void endGame(){
        switch (gameState) {
            case GameState.WON -> {
                gameWindow.gameStateProvider.setText("CONGRATULATIONS! YOU WON!");
            }
            case GameState.LOST -> {
                if(board.pegCount > 1)
                    gameWindow.gameStateProvider.setText("YOU LOST! " + board.pegCount + " PEGS REMAINING");
                else
                    gameWindow.gameStateProvider.setText("YOU LOST! LAST PEG IS NOT IN THE CENTER OF THE BOARD");
            }
            default -> throw new IllegalStateException("Invalid endgame condition");
        }

        resetGame();
    }

    public void resetGame(){
        gameState = GameState.INACTIVE;

        if(board.attended != null){
            board.attended.hasAttention = false;
            boardView.repaintPeg(board.attended);
            board.attended = null;
        }

        gameWindow.menu.enablables.forEach(e -> e.setEnabled(false));
        gameWindow.menu.disablables.forEach(d -> d.setEnabled(true));
    }

    //Game-Setting 

    public void changeBoardType(BoardType bt) {
        board.changeType(bt);
    }

    //Helper methods

    public void updatePeg(Peg peg, PegState pegState) {
        board.updatePeg(peg, pegState);
        boardView.repaintPeg(peg);
    }

    public void updatePeg(int x, int y, PegState pegState) {
        updatePeg(board.pegs[x][y], pegState);
    }

    public void changeAttended(int x, int y){
        if(board.attended != null){
            board.attended.hasAttention = false;
            boardView.repaintPeg(board.attended);
        }
        board.attended = board.pegs[x][y];
        board.attended.hasAttention = true;
        boardView.repaintPeg(board.attended);
    }

}
