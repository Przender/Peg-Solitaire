package peg_solitaire;

import javax.swing.JPanel;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.GridLayout;

public class BoardView extends JPanel
    implements Colorful {
    
    public static final Color defaultColor = new Color(147, 95, 50);
    public static Color currentColor = defaultColor;
    
    GameManager gameManager;
    Board board;
    PegView[][] pegViews = new PegView[7][7];

    public BoardView(GameManager gameManager) {
        super();
        setLayout(new GridLayout(7, 7));
        setFocusable(true);
        requestFocusInWindow();
        initializeBoard(gameManager);
    }

    public void initializeBoard(GameManager gameManager) {
        this.board = new Board();

        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                pegViews[x][y] = new PegView(board.pegs[x][y], gameManager);
                add(pegViews[x][y]);
            }
        }
    }

    public void repaintPeg(Peg peg) {
        pegViews[peg.x][peg.y].repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(currentColor);
        g.fillRect(0,0,getWidth(),getHeight());
    }

    public static void setColor(Color c){
        currentColor = c;
    }

    public static void resetColor(){
        currentColor = defaultColor;
    }
}
