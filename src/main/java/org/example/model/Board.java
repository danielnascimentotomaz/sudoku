package org.example.model;

import java.util.Collection;
import java.util.List;
import java.util.stream.Stream;

import static java.util.Objects.isNull;
import static java.util.Objects.nonNull;
import static org.example.model.GameStatusEnum.COMPLETE;
import static org.example.model.GameStatusEnum.INCOMPLETE;
import static org.example.model.GameStatusEnum.NON_STARTED;

public class Board {
    private final List<List<Space>> spaces;

    public Board(List<List<Space>> spaces) {
        this.spaces = spaces;
    }


    public List<List<Space>> getSpaces() {
        return spaces;
    }

    public GameStatusEnum getStatus() {
        Stream<Space> allSpaces = spaces.stream().flatMap(Collection::stream);

        //noneMatch Verdadeiro se nenhum espaço não fixo estiver preenchido.
        boolean nonStarted = allSpaces
                .noneMatch(space -> !space.isFixed() && nonNull(space.getActual()));

        if (nonStarted) {
            return NON_STARTED;
        }

        // Recria o stream porque já foi consumido
        allSpaces = spaces.stream().flatMap(Collection::stream);

        // Algum espaço ainda vazio
        boolean incomplete = allSpaces.anyMatch(space -> isNull(space.getActual()));

        if (incomplete) {
            return INCOMPLETE;
        }

        return COMPLETE;
    }

    public GameStatusEnum getStatusWithFor() {
        boolean hasFilledNonFixed = false; // indica se algum espaço não fixo foi preenchido
        boolean hasEmpty = false;          // indica se existe espaço vazio

        for (List<Space> row : spaces) {
            for (Space space : row) {
                if (!space.isFixed() && space.getActual() != null) {
                    hasFilledNonFixed = true;
                }
                if (space.getActual() == null) {
                    hasEmpty = true;
                }
            }
        }

        // Nenhum espaço não fixo foi preenchido → NON_STARTED
        if (!hasFilledNonFixed) {
            return GameStatusEnum.NON_STARTED;
        }

        // Existe espaço vazio → INCOMPLETE
        if (hasEmpty) {
            return GameStatusEnum.INCOMPLETE;
        }

        // Caso contrário → COMPLETE
        return GameStatusEnum.COMPLETE;
    }



    public boolean hasErrors() {
        // Se o jogo ainda não começou, não há como ter erros
        if (getStatus() == NON_STARTED) {
            return false;
        }

        // Percorre todos os espaços do tabuleiro e verifica se existe
        // algum espaço preenchido cujo valor seja igual ao esperado
        return spaces.stream()
                .flatMap(Collection::stream) // junta todas as listas de espaços em uma só
                .anyMatch(space ->           // verifica se existe pelo menos um espaço que...
                        nonNull(space.getActual()) &&               // já foi preenchido
                                space.getActual().equals(space.getExpected()) // e o valor preenchido é igual ao esperado
                );
    }

    public boolean changeValues(final int col, final int row,final int value){

        var space = spaces.get(col).get(row);
        if (space.isFixed()){
           return false;
        }

        space.setActual(value);// ✅ altera o próprio objeto dentro da lista

        return true;



    }

    public  boolean clearValue(final int col, final int row){
        var space = spaces.get(col).get(row);
        if (space.isFixed()){
            return false;
        }
        space.clearSpace();
        return true;


    }


    public void reset() {
        spaces.stream()
                .flatMap(List::stream) // transforma em stream de Space
                .filter(space -> !space.isFixed()) // pega apenas os não fixos
                .forEach(Space::clearSpace);       // limpa cada um
    }


    public void resetFor() {
        for (List<Space> row : spaces) {
            for (Space space : row) {
                if (!space.isFixed()) {
                    space.clearSpace(); // deixa o valor como null
                }
            }
        }
    }

    public boolean gameIsFinished(){
        return !hasErrors() && getStatus().equals(COMPLETE);
    }














}
