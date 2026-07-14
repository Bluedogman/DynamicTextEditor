package com.bluedogman99.dynamictexteditor;

//Death to optimization, I should script something to detect all used Java libraries to automate
//imports but for now this is easier.
import javax.swing.*;
import java.awt.*;

//Documentation merchant
public class DynamicTextEditor {
    //Declare text editor properties
    JFrame frame;
    JMenuBar menuBar;
    //MenuBar items
    JMenu file, edit;
    //File menu items
    JMenuItem newFile, openFile, saveFile;
    //Edit menu items
    JMenuItem cut, copy, paste, selectAll, close, teto;

    JTextArea textArea;

    DynamicTextEditor(){
        //Initialize a frame
        frame = new JFrame("DymanicTextEditor");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        textArea = new JTextArea();

        JScrollPane scrollPane = new JScrollPane(textArea);

        menuBar = new JMenuBar();

        //Giving them names so we can unlock Bankai
        file = new JMenu("File");
        edit = new JMenu("Edit");

        //Initialize file menu items
        newFile = new JMenuItem("New Window");
        openFile = new JMenuItem("Open File");
        saveFile = new JMenuItem("Save File");
        file.add(newFile);
        file.add(openFile);
        file.add(saveFile);

        //Initialize edit menu items
        cut = new JMenuItem("Cut");
        copy = new JMenuItem("Copy");
        paste = new JMenuItem("Paste");
        selectAll = new JMenuItem("Select all");
        close = new JMenuItem("Close");
        teto = new JMenuItem("Teto");
        edit.add(cut);
        edit.add(copy);
        edit.add(paste);
        edit.add(selectAll);
        edit.add(close);
        edit.add(teto);

        //Add menus to menu bar
        menuBar.add(file);
        menuBar.add(edit);

        frame.setJMenuBar(menuBar);
        frame.add(scrollPane, BorderLayout.CENTER);

        //Code for multiple monitors because I am a bougie bih
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        GraphicsDevice[] screens = ge.getScreenDevices();

        GraphicsConfiguration gc = screens[0].getDefaultConfiguration();
        Rectangle screenbounds = gc.getBounds();

        Insets screenInsets = Toolkit.getDefaultToolkit().getScreenInsets(gc);

        int x = screenbounds.x + screenInsets.left;
        int y = screenbounds.y + screenInsets.top;
        int width = screenbounds.width - screenInsets.left - screenInsets.right;
        int height = screenbounds.height - screenInsets.top - screenInsets.bottom;

        frame.getContentPane().setPreferredSize(new Dimension(width, height));
        frame.pack();
        frame.setLocation(x, y);

        frame.setVisible(true);
    }
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        DynamicTextEditor textEditor = new DynamicTextEditor();

    }
}