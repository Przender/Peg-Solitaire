package peg_solitaire;

enum BoardType{
    ENGLISH,
    EUROPEAN
}

public class Board {

    Peg[][] pegs = new Peg[7][7];
    Peg attended, selected;
    int pegCount;

    BoardType type = BoardType.ENGLISH;

    public Board() {
        initializePegs(false);
    }

    private void initializePegs(boolean reset) {
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                if (!reset) {
                    pegs[x][y] = new Peg(x, y);
                } else{
                    pegs[x][y].state = PegState.PEG;
                }
            }
        }

        for (int y = 0; y < 2; y++){
            for (int x = 0; x < 2; x++){
                updatePeg(x, y, PegState.EMPTY);
                updatePeg(6-x, y, PegState.EMPTY);
                updatePeg(x, 6-y, PegState.EMPTY);
                updatePeg(6-x, 6-y, PegState.EMPTY);
            }
        }

        updatePeg(3, 3, PegState.HOLE);
        pegCount = 32;

        if(reset && type == BoardType.EUROPEAN){
            updatePeg(1, 1, PegState.PEG);
            updatePeg(5, 1, PegState.PEG);
            updatePeg(1, 5, PegState.PEG);
            updatePeg(5, 5, PegState.PEG);
            pegCount += 4;
        }
    }

    public void changeType(BoardType bt) {
        if(type == bt) return;

        switch(type) {
            case BoardType.EUROPEAN -> {
                type = BoardType.ENGLISH;
                updatePeg(1, 1, PegState.EMPTY);
                updatePeg(5, 1, PegState.EMPTY);
                updatePeg(1, 5, PegState.EMPTY);
                updatePeg(5, 5, PegState.EMPTY);
            }
            case BoardType.ENGLISH -> {
                type = BoardType.EUROPEAN;
                updatePeg(1, 1, PegState.PEG);
                updatePeg(5, 1, PegState.PEG);
                updatePeg(1, 5, PegState.PEG);
                updatePeg(5, 5, PegState.PEG);
            }
        }
        
    }

    public void updatePeg(int x, int y, PegState newState){
        pegs[x][y].updateState(this, newState);
    }

    public void updatePeg(Peg peg, PegState newState){
        updatePeg(peg.x, peg.y, newState);
    }

    public void reset(){
        initializePegs(true);
    }
}
