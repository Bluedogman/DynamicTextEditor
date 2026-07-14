package com.bluedogman99.dynamictexteditor;

//Death to optimization, I should script something to detect all used Java libraries to automate
//imports but for now this is good enough.
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

//Documentation merchant
public class DynamicTextEditor implements ActionListener {
    //Declare text editor properties
    JFrame frame;
    JMenuBar menuBar;
    //MenuBar items
    JMenu file, edit;
    //File menu items
    JMenuItem newFile, openFile, saveFile, closeFile;
    //Edit menu items
    JMenuItem cut, copy, paste, selectAll, teto;

    JMenuItem explosion;

    JTextArea textArea;

    DynamicTextEditor(){
        //Initialize a frame
        frame = new JFrame("DymanicTextEditor");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        textArea = new JTextArea();

        JScrollPane scrollPane = new JScrollPane(textArea);

        menuBar = new JMenuBar();

        //Giving them names so we can unlock Bankai
        file = new JMenu("File");
        edit = new JMenu("Edit");
        explosion = new JMenuItem("Explosion!!!");

        //Initialize file menu items
        newFile = new JMenuItem("New Window");
        openFile = new JMenuItem("Open File");
        saveFile = new JMenuItem("Save File");
        closeFile = new JMenuItem("Close File");

        //Add action listeners to file menu items
        newFile.addActionListener(this);
        openFile.addActionListener(this);
        saveFile.addActionListener(this);
        closeFile.addActionListener(this);

        //add menu items to the file menu
        file.add(newFile);
        file.add(openFile);
        file.add(saveFile);
        file.add(closeFile);

        //Initialize edit menu items
        cut = new JMenuItem("Cut");
        copy = new JMenuItem("Copy");
        paste = new JMenuItem("Paste");
        selectAll = new JMenuItem("Select all");
        teto = new JMenuItem("Teto");

        //Add action listeners to edit menu items
        cut.addActionListener(this);
        copy.addActionListener(this);
        paste.addActionListener(this);
        selectAll.addActionListener(this);
        teto.addActionListener(this);

        //add menu items to the edit menu
        edit.add(cut);
        edit.add(copy);
        edit.add(paste);
        edit.add(selectAll);
        edit.add(teto);

        //explosion action listener
        explosion.addActionListener(this);

        //Add top-level menus to menu bar
        menuBar.add(file);
        menuBar.add(edit);
        menuBar.add(explosion);

        frame.setJMenuBar(menuBar);
        frame.add(scrollPane, BorderLayout.CENTER);

        //Code for multiple monitors because I am a bougie bih
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        GraphicsDevice[] screens = ge.getScreenDevices();
        GraphicsConfiguration gc = screens[0].getDefaultConfiguration();
        Rectangle screenbounds = gc.getBounds();

        //This allows me to take taskbar and other things that may obstruct our window's view into account when rendering the frame
        Insets screenInsets = Toolkit.getDefaultToolkit().getScreenInsets(gc);

        //Set frame dimensions
        int x = screenbounds.x + screenInsets.left;
        int y = screenbounds.y + screenInsets.top;
        int width = screenbounds.width - screenInsets.left - screenInsets.right;
        int height = screenbounds.height - screenInsets.top - screenInsets.bottom;

        //Doing a lot of extra work because frame.setBounds() does not work well with Insets
        frame.getContentPane().setPreferredSize(new Dimension(width, height));
        frame.pack();
        frame.setLocation(x, y);

        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        //File menu action events
        if (e.getSource()==newFile) {
            DynamicTextEditor textEditor = new DynamicTextEditor();
        }
        if (e.getSource()==openFile) {
            File file_to_load = openFileChooser(frame, "Open File", "Files:", "open");
            if (file_to_load != null) {
                try {
                    String content = java.nio.file.Files.readString(file_to_load.toPath());
                    textArea.setText(content);
                } catch (IOException ioException) {
                    JOptionPane.showMessageDialog(frame, "Error loading File");
                }
            }
        }
        if (e.getSource()==saveFile) {
            File file_to_save = openFileChooser(frame, "Save File", "Text Files (*.txt", "save");
            if (file_to_save != null) {
                try (BufferedWriter writer = new BufferedWriter(new FileWriter(file_to_save))) {
                    writer.write(textArea.getText());
                    JOptionPane.showMessageDialog(frame, "File saved successfully");
                } catch (IOException ioException) {
                    JOptionPane.showMessageDialog(frame, "Error saving file!");
                }
            }
        }
        if (e.getSource()==closeFile) {
            System.exit(0);
        }
        //Edit menu action events
        if (e.getSource()==cut){
            textArea.cut();
        }
        if (e.getSource()==copy) {
            textArea.copy();
        }
        if (e.getSource()==paste) {
            textArea.paste();
        }
        if (e.getSource()==selectAll) {
            textArea.selectAll();
        }
        if (e.getSource()==teto) { //Absolutely necessary don't even think about touching this
            textArea.replaceSelection("teto");
        }
        if (e.getSource()==explosion) {
            JDialog wipDialog = new JDialog(frame, "I'm lazy and it is past midnight", true);
            wipDialog.setSize(250, 120);
            wipDialog.setLayout(new java.awt.BorderLayout(10, 10));

            JLabel message = new JLabel("I'm so tired I haven't finished this and Java is so verbose", SwingConstants.CENTER);
            wipDialog.add(message, java.awt.BorderLayout.CENTER);

            JButton okButton = new JButton("OK");
            okButton.addActionListener(_ -> wipDialog.dispose()); // Closes the dialog
            wipDialog.add(okButton, java.awt.BorderLayout.SOUTH);

            wipDialog.setLocationRelativeTo(frame);
            wipDialog.setVisible(true);
        }
    }

    public static File openFileChooser(JFrame parent, String title, String description, String type, String... extensions) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle(title);
        fileChooser.setAcceptAllFileFilterUsed(true); //yes "All Files" option

        if (extensions != null && extensions.length > 0) {
            FileNameExtensionFilter filter = new FileNameExtensionFilter(description, extensions);
            fileChooser.setFileFilter(filter);
        }

        if (type.equalsIgnoreCase("open")) {
            int userSelection = fileChooser.showOpenDialog(parent);
            if (userSelection == JFileChooser.APPROVE_OPTION) {
                return fileChooser.getSelectedFile();
            }
        } else if (type.equalsIgnoreCase("save")) {
            int userSelection = fileChooser.showSaveDialog(parent);
            if (userSelection == JFileChooser.APPROVE_OPTION) {
                return fileChooser.getSelectedFile();
            }
        }
        return null;
    }
    /*
    Too much work right now, removing the button of death, sorry Megumin
    public static void SecureExplosion(JFrame parentFrame) {
        JDialog confirmDialog = new JDialog(parentFrame, "Are you sure?", true);
        confirmDialog.add(new JLabel("Are you sure?!"));

        confirmDialog.setSize(300, 150);
        confirmDialog.setLocationRelativeTo(parentFrame);
        confirmDialog.setVisible(true);

        String operatingSystem = System.getProperty("os.name").toLowerCase();
        ProcessBuilder pb;

        if (operatingSystem.contains("win")) {
            pb = new ProcessBuilder("Shutdown", "-s", "-t", "-0");
        } else if (operatingSystem.contains("nix") || operatingSystem.contains("nux")) {
            pb = new ProcessBuilder("shutdown", "-h", "now");
        } else {
            System.out.println("Unsupported operating system.");
            return;
        }
        try {
            pb.start();
        } catch (IOException explosion_e) {
            System.out.println("Our plans have been foiled");
            explosion_e.printStackTrace();
        }
    }
*/

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        DynamicTextEditor textEditor = new DynamicTextEditor();

    }
}