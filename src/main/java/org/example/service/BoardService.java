package org.example.service;

import org.example.model.Board;
import org.example.model.GameStatusEnum;
import org.example.model.Space;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class BoardService {
    private  final  static int BOARD_LIMIT = 9;
    private  final Board board;


    public BoardService(final Map<String,String> gameConfig ) {
        this.board = new Board(initBoard(gameConfig));
    }

    private List<List<Space>> initBoard(Map<String, String> gameConfig) {

        List<List<Space>> spaces = new ArrayList<>();

        for (int i = 0; i < BOARD_LIMIT; i++){
            List<Space> row = new ArrayList<>(); // cria a linha nova
            for (int j = 0; j < BOARD_LIMIT; j++){
                var positionConfig =gameConfig.get("%s,%s".formatted(i,j));// pega a string da posição no mapa(ex: "5,true")
                if (positionConfig == null) {
                    // caso não exista valor no mapa, define padrão
                    positionConfig = "0,false"; // exemplo: expected = 0, fixed = false
                }
                var expected = Integer.parseInt(positionConfig.split(",")[0]);// pega a 1ª parte e converte p/ int
                var fixed = Boolean.parseBoolean(positionConfig.split(",")[1]);// pega a 2ª parte e converte p/ boolean
                Space currentSpace = new Space(expected,fixed);
                row.add(currentSpace); // adiciona célula na linha
            }
            spaces.add(row); // adiciona a linha completa na lista principal

        }

       return spaces;
    }

    public List<List<Space>> getSpace(){

        return this.board.getSpaces();

    }

    public void reset(){
        this.board.reset();

    }

    public boolean hasErrors(){
        return this.board.hasErrors();
    }

    public GameStatusEnum getStatus(){
        return this.getStatus();
    }

    public boolean gameIsFinished(){
        return this.board.gameIsFinished();
    }













}
