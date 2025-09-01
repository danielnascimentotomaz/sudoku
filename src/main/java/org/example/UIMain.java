package org.example;

import org.example.ui.custom.frame.MainFrame;
import org.example.ui.custom.panel.MainPanel;
import org.example.ui.custom.scream.MainScreen;

import javax.swing.*;
import java.awt.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class UIMain {

    public static void main(String[] args){

        var gameConfig= Stream.of(args).collect(Collectors.toMap(
                k -> k.split(";")[0],
                v -> v.split(";")[1]));


        var mainsScreen = new MainScreen(gameConfig);


        mainsScreen.buildMainScreen();


    }

}
