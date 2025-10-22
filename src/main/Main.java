package main;


import javax.swing.*;

import model.Admin;
import model.Passenger;
import ui.*;

public class Main {
    public static void main(String[] args) {
        // Schedule a job for the event-dispatching thread:
        // creating and showing this application's GUI.
        SwingUtilities.invokeLater(() -> new LoginFrame());
    }
}
