package peg_solitaire;

import java.awt.BorderLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.*;

public class GameWindow extends JFrame {
    GameMenu menu;
    BoardView boardView;
    JLabel gameStateProvider = new JLabel("AWAITING TO START THE GAME");
    GameManager gameManager;
    CustomizationManager customizationManager;
    AppController appController;

    public GameWindow() {
        setTitle("Peg Solitaire");
        setSize(600, 600);
        setLocationRelativeTo(null);
        //setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        gameStateProvider.setHorizontalAlignment(SwingConstants.CENTER);
        add(gameStateProvider, BorderLayout.SOUTH);

        gameManager = new GameManager(this);

        boardView = new BoardView(gameManager);
        add(boardView, BorderLayout.CENTER);
        gameManager.assignBoard(this);

        customizationManager = new CustomizationManager(this);

        appController = new AppController(this);

        menu = new GameMenu(gameManager, customizationManager, appController);
        setJMenuBar(menu);
        gameManager.menu = menu;

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e){
                appController.closeApp();
            }
        });
        
        setVisible(true);
    }
}