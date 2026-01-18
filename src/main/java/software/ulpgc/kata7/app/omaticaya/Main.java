package software.ulpgc.kata7.app.omaticaya;

import software.ulpgc.kata7.app.Desktop;
import software.ulpgc.kata7.app.MovieDeserializer;
import software.ulpgc.kata7.app.RemoteStore;

import javax.swing.*;


public class Main extends JFrame {

    private static final String url = "https://datasets.imdbws.com/title.basics.tsv.gz";


    public static void main(String[] args) {
        Desktop.with(new RemoteStore(url, MovieDeserializer::fromTsv))
                .display()
                .setVisible(true);
    }
}

