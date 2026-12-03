package view;

import interface_adapter.browse_tutors.BrowseTutorsViewModelListener;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BrowseTutorsView extends JPanel implements ActionListener, BrowseTutorsViewModelListener {


    public void actionPerformed(ActionEvent evt) {
        System.out.println("Click " + evt.getActionCommand());
    }
}
