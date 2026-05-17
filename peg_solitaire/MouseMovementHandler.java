package peg_solitaire;

import java.awt.event.MouseEvent;

public class MouseMovementHandler {
    GameManager gameManager;

    public MouseMovementHandler(GameManager gameManager) {
        this.gameManager = gameManager;
    }
    
    public void mouseEnteredPeg(Peg peg, MouseEvent e) {
        GameState gameState = gameManager.gameState;
        Board board = gameManager.board;
        BoardView boardView = gameManager.boardView;
        Peg attended = gameManager.board.attended;

        if(gameState != GameState.RUNNING) return;
        if(peg.state == PegState.EMPTY) return;

        if(board.attended != null){
            board.attended.hasAttention = false;
            boardView.repaintPeg(attended);
            board.attended = null;
        }
        peg.hasAttention = true;
        board.attended = peg;
        boardView.repaintPeg(peg);
    }

    public void mouseExitedPeg(Peg peg, MouseEvent e){
        GameState gameState = gameManager.gameState;
        Board board = gameManager.board;
        BoardView boardView = gameManager.boardView;

        if(gameState != GameState.RUNNING) return;
        if(peg.state == PegState.EMPTY) return;

        peg.hasAttention = false;
        if(board.attended.equals(peg)){
            board.attended = null;
        }
        boardView.repaintPeg(peg);
    }

    public void mouseClickedPeg(Peg peg, MouseEvent e){
        GameState gameState = gameManager.gameState;
        Board board = gameManager.board;
        BoardView boardView = gameManager.boardView;

        if(gameState != GameState.RUNNING) return;
        if(peg.state == PegState.EMPTY) return;

        if(peg.state == PegState.PEG && board.selected == null){
            if(board.attended != peg){
                gameManager.changeAttended(peg.x, peg.y);
            }
            peg.isSelected = true;
            board.selected = peg;
            boardView.repaintPeg(peg);
            return;
        }

        if(peg.isSelected){
            peg.isSelected = false;
            board.selected = null;
            boardView.repaintPeg(peg);
            return;
        }

        if(peg.state == PegState.HOLE && board.selected != null){
            if( (peg.x == board.selected.x) && 
                (Math.abs(peg.y - board.selected.y) == 2)){
                
                gameManager.updatePeg(peg.x, Math.min(peg.y, board.selected.y) + 1, PegState.HOLE);
                gameManager.updatePeg(board.selected, PegState.HOLE);
                board.selected = null;

                gameManager.updatePeg(peg, PegState.PEG);
                //updateState(PegState.PEG);    //state not updating in Board properly

                peg.isSelected = false;

                gameManager.changeAttended(peg.x, peg.y);
                gameManager.updateGame();

                return;
            }
            if((peg.y == board.selected.y) && (Math.abs(peg.x - board.selected.x) == 2)){
                gameManager.updatePeg(Math.min(peg.x, board.selected.x) + 1, peg.y, PegState.HOLE);
                gameManager.updatePeg(board.selected, PegState.HOLE);
                board.selected = null;

                gameManager.updatePeg(peg, PegState.PEG);
                //updateState(PegState.PEG);
                peg.isSelected = false;

                gameManager.changeAttended(peg.x, peg.y);
                gameManager.updateGame();
            }
        }
    }
}
