package org.example.ui.custom.scream;

import org.example.model.Space;
import org.example.service.BoardService;
import org.example.service.EventEnum;
import org.example.service.NotifierService;
import org.example.ui.custom.button.CheckGameStatusButton;
import org.example.ui.custom.button.FinishGameButton;
import org.example.ui.custom.button.ResetButton;
import org.example.ui.custom.frame.MainFrame;
import org.example.ui.custom.input.NumberText;
import org.example.ui.custom.panel.MainPanel;
import org.example.ui.custom.panel.SudokuSector;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class MainScreen {

    private final static Dimension dimension = new Dimension(600,600);


    private final BoardService boardService;

    private JButton finishGameButton;
    private JButton checkGameStatusButton;
    private JButton resetButton;
    private final NotifierService notifierService;


    public MainScreen(final Map<String,String> gameConfig) {
        this.boardService = new BoardService(gameConfig);
        this.notifierService = new NotifierService();
    }

    public void buildMainScreen(){
        MainPanel mainPanel = new MainPanel(dimension);
        JFrame mainFrame = new MainFrame(dimension,mainPanel);
        for (int r = 0; r< 9; r+=3){
            var endRow = r + 2;
            for (int c = 0; c < 9 ; c+=3){
                var endCol = c + 2;

                var spaces = getSpacesFromSector(boardService.getSpace(),c,endCol,r,endRow);
                JPanel sector = generateSection(spaces);
                mainPanel.add(sector);
            }

        }

        // Métodos
        addResetButton(mainPanel);
        addCheckGameStatusButton(mainPanel);
        addFinishgameButton(mainPanel);

        mainFrame.revalidate();
        mainFrame.repaint();

    }


    private List<Space> getSpacesFromSector(List<List<Space>> spaces,
                                            final int initcol,

                                            final int endCol,
                                            final int initRow,
                                            final int endRow
    ){

        List<Space> spaceSector = new ArrayList<>();
        for (int r = initRow; r <= endRow; r++){

            for(int c = initcol; c <= endCol; c++){
                spaceSector.add(spaces.get(c).get(r));
            }
        }

        return spaceSector;

    }



    private JPanel generateSection(final List<Space> spaces){

        // Fazendo Map de spaces para NumberText
        List<NumberText>  fields = new ArrayList<>(spaces.stream().map(NumberText::new).toList());

        fields.forEach(t -> notifierService.subscribe(EventEnum.CLEAR_SPACE,t));

        return new SudokuSector(fields);
    }





    private void addFinishgameButton(MainPanel mainPanel) {

        // lógica de cada botão
        finishGameButton = new FinishGameButton(e ->{
            if (boardService.gameIsFinished()){
                JOptionPane.showMessageDialog(null,"Parabéns você concluiu o jogo");
                resetButton.setEnabled(false);
                checkGameStatusButton.setEnabled(false);
                finishGameButton.setEnabled(false);
            }else {
                var message = "Seu jogo tem alguma inconsistência, ajuste e tente novamente";
                JOptionPane.showMessageDialog(null,message);
            }

        });


        // Adcionando o botão no Painel
        mainPanel.add(finishGameButton);
    }

    private void addCheckGameStatusButton(MainPanel mainPanel) {

        // lógica de cada botão
        checkGameStatusButton = new CheckGameStatusButton(e ->{
            boolean hasErrors = boardService.hasErrors();
            var gameStatus = boardService.getStatus();

            var message = switch (gameStatus){
                case NON_STARTED -> "O jogo ainda não foi iniciado";
                case INCOMPLETE ->  "Jogo está incompleto";
                case COMPLETE -> "O jogo está completo";
            };

            message += hasErrors ? " e contém erros" : " e não contém erros";

            JOptionPane.showMessageDialog(null ,message);

        });

        // Adcionando o botão no Painel
        mainPanel.add(checkGameStatusButton);
    }

    private void addResetButton(MainPanel mainPanel) {

        // lógica de cada botão
        resetButton = new ResetButton(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                var dialogResult = JOptionPane.showConfirmDialog(
                        null,
                        "Deseja realmente reiniciar?",
                        "Limpar o jogo",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE
                );

                if (dialogResult == 0){
                    boardService.reset();
                    notifierService.notify(EventEnum.CLEAR_SPACE);
                }
            }
        });

        // Adcionando o botão no Painel
        mainPanel.add(resetButton);

    }


}
