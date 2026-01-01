package org.example;


import org.example.Data.Database;
import org.example.Gui.MainScrean;

public class Main {
public static void main(String[] args) {
        Database db = new Database();
        new MainScrean(db);
    MainScrean frame = new MainScrean(db);
    frame.setVisible(true);

}
}