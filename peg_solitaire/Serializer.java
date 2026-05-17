package peg_solitaire;

import java.awt.Color;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public final class Serializer {
    private static final Serializer INSTANCE = new Serializer();
    private static final String SAVE_FILE = "solitaire.ser";

    private Serializer() {}
    public static Serializer getInstance() {
        return INSTANCE;
    }

    public void saveState(GameManager gameManager){
        if(gameManager.gameState != GameState.RUNNING) return;
        
        try (FileOutputStream file = new FileOutputStream(SAVE_FILE);
            ObjectOutputStream out = new ObjectOutputStream(file)) {
            
            Board board = gameManager.board;

            char[][] boardStateInfo = new char[7][7];
            for(int x = 0; x < 7; x++){
                for(int y = 0; y < 7; y++){
                    boardStateInfo[x][y] = 
                    switch(board.pegs[x][y].state){
                        case PegState.PEG -> 'X';
                        case PegState.HOLE -> 'O';
                        case PegState.EMPTY -> ' ';
                    };
                }
            }
            out.writeObject(PegView.currentColor);
            out.writeObject(PegView.currentOutlineColor);
            out.writeObject(BoardView.currentColor);
            out.writeObject(board.pegCount);
            out.writeObject(board.type);
            out.writeObject(boardStateInfo);
            //System.out.println("Board has been serialized");

        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public void tryToRecover(GameManager gameManager){
        try (FileInputStream file = new FileInputStream(SAVE_FILE);
            ObjectInputStream in = new ObjectInputStream(file)) {

            Board board = gameManager.board;

            PegView.setColor((Color) in.readObject());
            PegView.currentOutlineColor = (Color) in.readObject();
            BoardView.currentColor = (Color) in.readObject();
            board.pegCount = (int) in.readObject();
            board.type = (BoardType) in.readObject();

            char[][] boardStateInfo = (char[][]) in.readObject();
            
            
            for(int x = 0; x < 7; x++){
                for(int y = 0; y < 7; y++){
                    board.pegs[x][y].state = 
                        switch(boardStateInfo[x][y]){
                            case 'X' -> PegState.PEG;
                            case 'O' -> PegState.HOLE;
                            case ' ' -> PegState.EMPTY;
                            default -> throw new IllegalStateException("Incorrect peg state from serialized data.");
                        };
                }
            }
            
            gameManager.boardView.repaint();
            
            deleteSave();
            //consolePrint();
            gameManager.gameState = GameState.RESETED;

            //System.out.println("Board has been deserialized");

        } catch (IOException ex) {
           System.out.println("IOException is caught. Maybe no file?");
           //ex.printStackTrace();
        } catch (ClassNotFoundException ex) {
            throw new AssertionError(ex);
        }
    }

    public void deleteSave(){
        File f = new File(SAVE_FILE);
        f.delete();
    }

}
