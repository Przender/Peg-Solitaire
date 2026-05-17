package peg_solitaire;

enum PegState {
    HOLE,
    PEG,
    EMPTY
}

public class Peg {

    PegState state = PegState.PEG;
    int x, y;

    boolean hasAttention = false;
    boolean isSelected = false;

    public Peg(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void updateState(Board board, PegState newState){
        state = newState;

        if(newState != PegState.PEG) 
            isSelected = false;

        board.pegCount += (newState == PegState.PEG) ? 1 : -1;
    }

}
