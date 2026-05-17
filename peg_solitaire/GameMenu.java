package peg_solitaire;

import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import javax.swing.*;

public class GameMenu extends JMenuBar {
    GameManager gameManager;
    CustomizationManager customizationManager;
    AppController appController;

    ArrayList<JMenuItem> disablables = new ArrayList<>();   //disabled during gameplay
    ArrayList<JMenuItem> enablables = new ArrayList<>();    //disabled outside of gameplay
    JMenuItem newGameQuick = new JMenuItem("Start Game");   //immidiately start a new game
    JMenuItem recoverGame = new JMenuItem("Recover Game");  //saved to toggle whether it's possible to save

    public GameMenu(GameManager gameManager, CustomizationManager customizationManager, AppController appController) {
        super();
        this.gameManager = gameManager;
        this.customizationManager = customizationManager;
        this.appController = appController;

        initializeGameGroup();
        initializeMovesGroup();
        initializeCustomizationGroup();

        // align the rest of the menu bar items to the right
        this.add(Box.createHorizontalGlue());
        
        initializeHelpGroup();

        disablables.forEach(e -> e.setEnabled(true));
        enablables.forEach(e -> e.setEnabled(false));
    }

    private void initializeGameGroup(){
        JMenu game = new JMenu("Game");
        add(game);

        //Start Game
        addGameGroupItem(game, newGameQuick, KeyEvent.VK_N, e -> gameManager.startGame());

        //Setup New Game
        JMenuItem newGame = new JMenuItem("Setup New Game");
        addGameGroupItem(game, newGame, KeyEvent.VK_M, e -> {
            gameManager.resetGame();
            gameManager.board.reset();
            gameManager.serializer.deleteSave();
            newGameQuick.setText("Start Game");
        });
        enablables.add(newGame);

        
        //Recover Game
        addGameGroupItem(game, recoverGame, KeyEvent.VK_R, e -> {
            gameManager.serializer.tryToRecover(gameManager);
            gameManager.startGame();
        });

        if(!Files.exists(Paths.get("solitaire.ser")))
            recoverGame.setEnabled(false);

        game.addSeparator();

        //Exit
        JMenuItem exitGame = new JMenuItem("Exit");
        addGameGroupItem(game, exitGame, KeyEvent.VK_Q, e -> appController.closeApp());
    }

    private void initializeMovesGroup(){
        JMenu movement = new JMenu("Moves");
        add(movement);

        //Select Peg Submenu
        JMenu move = new JMenu("Select Peg");
        movement.add(move);

        JMenuItem up = new JMenuItem("Up");
        JMenuItem down = new JMenuItem("Down");
        JMenuItem left = new JMenuItem("Left");
        JMenuItem right = new JMenuItem("Right");

        addMovesGroupItem(move, up, KeyEvent.VK_W, e -> gameManager.keyboardMovementHandler.moveUp());
        addMovesGroupItem(move, down, KeyEvent.VK_S, e -> gameManager.keyboardMovementHandler.moveDown());
        addMovesGroupItem(move, left, KeyEvent.VK_A, e -> gameManager.keyboardMovementHandler.moveLeft());
        addMovesGroupItem(move, right, KeyEvent.VK_D, e -> gameManager.keyboardMovementHandler.moveRight());

        //Select Jump Submenu
        JMenu jump = new JMenu("Jump");
        movement.add(jump);

        JMenuItem jup = new JMenuItem("Upwards");
        JMenuItem jdown = new JMenuItem("Downwards");
        JMenuItem jleft = new JMenuItem("to the Left");
        JMenuItem jright = new JMenuItem("to the Right");

        addMovesGroupItem(jump, jup, KeyEvent.VK_UP, e -> gameManager.keyboardMovementHandler.jumpUp());
        addMovesGroupItem(jump, jdown, KeyEvent.VK_DOWN, e -> gameManager.keyboardMovementHandler.jumpDown());
        addMovesGroupItem(jump, jleft, KeyEvent.VK_LEFT, e -> gameManager.keyboardMovementHandler.jumpLeft());
        addMovesGroupItem(jump, jright, KeyEvent.VK_RIGHT, e -> gameManager.keyboardMovementHandler.jumpRight());
    }

    private void initializeCustomizationGroup(){
        JMenu settings = new JMenu("Settings");
        add(settings);

        JLabel boardTypeLabel = new JLabel(" Board Type:");
        settings.add(boardTypeLabel);

        ButtonGroup boardTypes = new ButtonGroup();
        JRadioButtonMenuItem english = new JRadioButtonMenuItem("English Solitaire");
        addMenuItem(settings, english, e -> gameManager.changeBoardType(BoardType.ENGLISH));

        JRadioButtonMenuItem european = new JRadioButtonMenuItem("European Solitaire");
        addMenuItem(settings, european, e -> gameManager.changeBoardType(BoardType.EUROPEAN));

        boardTypes.add(english);
        boardTypes.add(european);

        disablables.add(english);
        disablables.add(european);

        boardTypes.setSelected(english.getModel(), true);

        settings.addSeparator();

        JLabel customizationLabel = new JLabel(" Customization:");
        settings.add(customizationLabel);

        JMenuItem backgroundColor = new JMenuItem("Background Color");
        addMenuItem(settings, backgroundColor, e -> customizationManager.chooseBackgroundColor(false));

        JMenuItem pegOutlineColor = new JMenuItem("Peg Outline Color");
        addMenuItem(settings, pegOutlineColor, e -> customizationManager.choosePegOutlineColor(false));

        JMenu pegFillColorMenu = new JMenu("Peg Fill Color");
        settings.add(pegFillColorMenu);

        ButtonGroup pegFillColor = new ButtonGroup();
        JCheckBoxMenuItem defaultFill = new JCheckBoxMenuItem("default");
        JCheckBoxMenuItem redFill = new JCheckBoxMenuItem("Red");
        JCheckBoxMenuItem blueFill = new JCheckBoxMenuItem("Blue");
        JCheckBoxMenuItem greenFill = new JCheckBoxMenuItem("Green");
        JCheckBoxMenuItem yellowFill = new JCheckBoxMenuItem("Yellow");

        addColorMenuItem(pegFillColorMenu, pegFillColor, defaultFill, e -> customizationManager.choosePegColor(null));
        addColorMenuItem(pegFillColorMenu, pegFillColor, redFill, e -> customizationManager.choosePegColor(Color.RED));
        addColorMenuItem(pegFillColorMenu, pegFillColor, blueFill, e -> customizationManager.choosePegColor(Color.BLUE));
        addColorMenuItem(pegFillColorMenu, pegFillColor, greenFill, e -> customizationManager.choosePegColor(Color.GREEN));
        addColorMenuItem(pegFillColorMenu, pegFillColor, yellowFill, e -> customizationManager.choosePegColor(Color.YELLOW));

        settings.addSeparator();

        JMenuItem resetColors = new JMenuItem("reset to default");
        addMenuItem(settings, resetColors, e -> customizationManager.resetColors());
    }

    private void initializeHelpGroup(){
        JMenu help = new JMenu("Help");
        add(help);

        JMenuItem aboutGame = new JMenuItem("About Game");
        addMenuItem(help, aboutGame, e -> appController.makePopupWindow(PopupWindowType.ABOUT_GAME));

        JMenuItem aboutApp = new JMenuItem("About Application");
        addMenuItem(help, aboutApp, e -> appController.makePopupWindow(PopupWindowType.ABOUT_APP));
    }

    private void addMenuItem(JMenu menu, JMenuItem item, ActionListener actionListener){
        item.addActionListener(actionListener);
        menu.add(item);
    }

    private void addGameGroupItem(JMenu menu, JMenuItem item, int mnemonic, ActionListener actionListener){
        addMenuItem(menu, item, actionListener);
        item.setMnemonic(mnemonic);
    }

    private void addMovesGroupItem(JMenu menu, JMenuItem item, int keyCode, ActionListener actionListener){
        addMenuItem(menu, item, actionListener);
        item.setAccelerator(KeyStroke.getKeyStroke(keyCode, 0));
        enablables.add(item);
    }

    private void addColorMenuItem(JMenu menu, ButtonGroup buttonGroup, JCheckBoxMenuItem item, ActionListener actionListener){
        addMenuItem(menu, item, actionListener);
        buttonGroup.add(item);
    }
}
