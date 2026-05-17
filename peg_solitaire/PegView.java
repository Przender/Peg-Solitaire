package peg_solitaire;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JPanel;

public class PegView extends JPanel
    implements Colorful {
    public static final Color defaultOutlineColor = new Color(99, 29, 0);
    public static final Color defaultColor = new Color(252, 229, 146);
    public static Color currentOutlineColor = defaultOutlineColor;
    public static Color currentColor = defaultColor;

    Peg peg;

    public PegView(Peg peg, GameManager gameManager) {
        super();

        this.peg = peg;

        setOpaque(false);
        
        addMouseListener(new MouseAdapter(){
            @Override
            public void mouseEntered(MouseEvent e){
                gameManager.mouseMovementHandler.mouseEnteredPeg(peg, e);
            }
            
            @Override
            public void mouseExited(MouseEvent e){
                gameManager.mouseMovementHandler.mouseExitedPeg(peg, e);
            }
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e){
                gameManager.mouseMovementHandler.mouseClickedPeg(peg, e);
            }
        });
    }

    public void updateState(Board board, PegState newState){
        peg.updateState(board, newState);
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.drawRect(0, 0, getWidth(), getHeight());

        // Do not draw anything if the peg is empty
        if(peg.state == PegState.EMPTY) return;

        int diameter = Math.min(getWidth()/5*4, getHeight()/5*4);

        // Draw an outline
        if(peg.state == PegState.PEG) g.setColor(currentOutlineColor);
        else g.setColor(Color.BLACK);
        g.fillOval((getWidth() - diameter)/2, (getHeight() - diameter)/2, diameter, diameter);

        // Draw a peg
        if(peg.state == PegState.PEG) g.setColor(currentColor);
        else g.setColor(Color.BLACK);
        g.fillOval((getWidth() - diameter + 5)/2, (getHeight() - diameter + 5)/2, diameter - 5, diameter - 5);

        // Highlight if selected
        if (peg.isSelected) {
            Graphics2D select = (Graphics2D) g;
            select.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.5f));
            g.setColor(Color.GREEN);
            g.fillOval((getWidth() - diameter)/2, (getHeight() - diameter)/2, diameter, diameter);
        }

        // Highlight if hovered above
        if (peg.hasAttention) {
            Graphics2D attention = (Graphics2D) g;
            attention.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.5f));
            g.setColor(Color.YELLOW);
            g.fillOval((getWidth() - diameter)/2, (getHeight() - diameter)/2, diameter, diameter);
        }
    }

    public static void setOutlineColor(Color c){
        currentOutlineColor = c;
    }

    public static void setColor(Color c){
        currentColor = c;
    }

    public static void resetColor(){
        currentOutlineColor = defaultOutlineColor;
        currentColor = defaultColor;
    }

}
