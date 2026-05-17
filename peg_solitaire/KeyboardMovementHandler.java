package peg_solitaire;

public class KeyboardMovementHandler {
    GameManager gameManager;

    public KeyboardMovementHandler(GameManager gameManager) {
        this.gameManager = gameManager;
    }

    public void moveUp() {
        move(0, -1);
    }

    public void moveDown() {
        move(0, 1);
    }

    public void moveLeft()  {
        move(-1, 0);
    }
    
    public void moveRight() {
        move(1, 0);
    }

    private void move(int addX, int addY) {
        Board board = gameManager.board;
        BoardView boardView = gameManager.boardView;
        Peg selected = gameManager.board.selected;
        Peg attended = gameManager.board.attended;

        if(board.attended == null) 
            board.attended = board.pegs[3][3];
        selected = board.selected;
        attended = board.attended;

        if(selected != null){
            selected.isSelected = false;
            if(attended == null){
                gameManager.changeAttended(selected.x, selected.y);
            }
            boardView.repaintPeg(selected);
            board.selected = null;
        }
        if(attended == null) attended = board.pegs[3][3];

        boolean movementCond = switch(addX + ", " + addY){
            case "0, -1"   -> attended.y-1 >= 0;    //up
            case "0, 1"    -> attended.y+1 <= 6;    //down
            case "-1, 0"   -> attended.x-1 >= 0;    //left
            case "1, 0"    -> attended.x+1 <= 6;    //right
            default -> throw new AssertionError(new IllegalStateException("Unexpected movement by keyboard"));
        };

        if(movementCond && (board.pegs[attended.x + addX][attended.y + addY].state != PegState.EMPTY)){
            gameManager.changeAttended(attended.x + addX, attended.y + addY);
        }
    }

    public void jumpUp() {
        jump(0, -1);
    }

    public void jumpDown() {
        jump(0, 1);
    }

    public void jumpLeft() {
        jump(-1, 0);
    }

    public void jumpRight() {
        jump(1, 0);
    }

    private void jump(int addX, int addY) {
        Board board = gameManager.board;
        Peg attended = gameManager.board.attended;

        attended = board.attended;
        
        boolean jumpCond = switch(addX + ", " + addY){
            case "0, -1"   -> attended.y >= 2;  //up
            case "0, 1"    -> attended.y <= 4;  //down
            case "-1, 0"   -> attended.x >= 2;  //left
            case "1, 0"    -> attended.x <= 4;  //right
            default -> throw new AssertionError(new IllegalStateException("Unexpected movement by keyboard"));
        };

        if((attended != null) && jumpCond
            && (board.pegs[attended.x + addX][attended.y + addY].state == PegState.PEG)
            && (board.pegs[attended.x + 2*addX][attended.y + 2*addY].state == PegState.HOLE)){
            
            gameManager.updatePeg(attended, PegState.HOLE);
            gameManager.updatePeg(attended.x + addX, attended.y + addY, PegState.HOLE);
            gameManager.updatePeg(attended.x + 2*addX, attended.y + 2*addY, PegState.PEG);
            gameManager.changeAttended(attended.x + 2*addX, attended.y + 2*addY);
            gameManager.updateGame();
        }
        
    }
}
