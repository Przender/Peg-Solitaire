package peg_solitaire;

import java.awt.BorderLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.swing.JDialog;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

enum PopupWindowType{
    ABOUT_GAME,
    ABOUT_APP
}

public class PopupTextWindow extends JDialog {
    
    PopupWindowType pwt;

    PopupTextWindow(PopupWindowType pwt) {

        setSize(600, 600);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
        setModal(true);

        this.pwt = pwt;

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e){
                dispose();
            }
        });

        String text = "Error: Source file not found";

        try {
            switch(pwt){
                case ABOUT_APP -> {
                    setTitle("About Application");
                    text = Files.readString(Path.of("aboutApp.txt"));
                }
                case ABOUT_GAME -> {
                    setTitle("About Game");
                    text = Files.readString(Path.of("aboutGame.txt"));
                }
            }
        } catch (IOException ex) {
            throw new AssertionError(ex);
        }

        JTextArea textArea = new JTextArea(text);
        textArea.setEditable(false);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
    }
}
