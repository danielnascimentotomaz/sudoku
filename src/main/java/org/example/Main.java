package org.example;


import org.example.model.Board;
import org.example.model.Space;
import org.example.util.BoardTemplate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static java.util.Objects.isNull;
import static java.util.Objects.nonNull;
import static org.example.util.BoardTemplate.BOARD_TEMPLATE;

public class Main {

    private final static Scanner scanner = new Scanner(System.in);
    private static Board board;
    private  final  static int BOARD_LIMIT = 9;
    private static final int MIN_POSITION_VALUE = 1;
    private static final int MAX_POSITION_VALUE = 9;
    private static final int MIN_VALUE = 1;
    private static final int MAX_VALUE = 9;



    public static void main(String[] args) {
       final  Map<String, String> positions = Stream.of(args).collect(Collectors.toMap(
               k -> k.split(";")[0],
               v -> v.split(";")[1]

       ));

       var option = -1;
       while (true){
           System.out.println("\n==================================");
           System.out.println("        🎮 MENU PRINCIPAL 🎮       ");
           System.out.println("==================================");
           System.out.println("╔══════════════════════════ MENU ═════════════════════════╗");
           System.out.println("║ 1️⃣  - 🆕 Iniciar novo jogo                              ║");
           System.out.println("║ 2️⃣  - ✏️  Colocar número                                ║");
           System.out.println("║ 3️⃣  - ❌ Remover número                                 ║");
           System.out.println("║ 4️⃣  - 👀 Visualizar jogo                                ║");
           System.out.println("║ 5️⃣  - 📊 Verificar status                               ║");
           System.out.println("║ 6️⃣  - 🧹 Limpar jogo                                    ║");
           System.out.println("║ 7️⃣  - 🏁 Finalizar jogo                                 ║");
           System.out.println("║ 8️⃣  - 🚪 Sair                                           ║");
           System.out.println("╚═════════════════════════════════════════════════════════╝\n");

           System.out.println("==================================");
           System.out.print("➡️ Escolha uma opção: ");

           option = scanner.nextInt();
           scanner.nextLine();

           switch (option){
               case 1 -> startGame(positions);
               case 2 -> inputNumber();
               case 3 -> removeNumber();
               case 4 -> showCurrentGame();
               case 5 -> showGameStatus();
               case 6 -> clearGame();
               case 7 -> finishGame();
               case 8 -> System.exit(0);
                   default -> System.out.println("Opção inválida Selecione uma das opções do menu");

           }

       }
       
        }

    private static void startGame(Map<String, String> positions) {
        if (nonNull(board)){
            System.out.println("O jogo ja foi iniciado");
            return;
        }

        List<List<Space>> spaces = new ArrayList<>();

        for (int i = 0; i < BOARD_LIMIT; i++){
            List<Space> row = new ArrayList<>(); // cria a linha nova
            for (int j = 0; j < BOARD_LIMIT; j++){
                var positionConfig = positions.get("%s,%s".formatted(i,j));// pega a string da posição no mapa(ex: "5,true")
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

        board = new Board(spaces);
        System.out.println("O Jogo esta pronto pra comecar");





    }

    private static void inputNumber() {
        if (isNull(board)){
            System.out.println("Jogo ainda não foi iniciado");
            return;
        }

        System.out.println("Informe a coluna que em que o número será inserido");
        int column = runUntilGetValidNumber(MIN_POSITION_VALUE,MAX_POSITION_VALUE);

        System.out.println("Informe a linha que em que o número será inserido");
        int row = runUntilGetValidNumber(MIN_POSITION_VALUE,MAX_POSITION_VALUE);


        System.out.printf("Informe o numero que vai entra na posicao [%s,%s]\n",column,row);
        int value = runUntilGetValidNumber(MIN_VALUE,MAX_VALUE);

        if (!board.changeValues(column,row,value)){
            System.out.printf("A posicao [%s,%s] tem um valor fixo\n",column,row);
        }

    }

    private static void removeNumber() {
        if(isNull(board)){
            System.out.println("O jogo ainda não foi iciciado");
            return;
        }

        System.out.println("Informe a coluna que em que o número será inserido");
        int column = runUntilGetValidNumber(MIN_POSITION_VALUE,MAX_POSITION_VALUE);

        System.out.println("Informe a linha que em que o número será inserido");
        int row = runUntilGetValidNumber(MIN_POSITION_VALUE,MAX_POSITION_VALUE);


        System.out.printf("Informe o numero que vai entra na posicao [%s,%s]\n",column,row);
        int value = runUntilGetValidNumber(MIN_VALUE,MAX_VALUE);

        if (!board.clearValue(column,row)){
            System.out.printf("A posicao [%s,%s] tem um valor fixo\n",column,row);
        }



    }

    private static void showCurrentGame(){
        if (isNull(board)){
            System.out.println("O jogo ainda não foi iniciado");
        }
        var args = new Object[BOARD_LIMIT * BOARD_LIMIT];
        var argPos = 0;

        for (int i = 0; i < BOARD_LIMIT; i++){
            for (var col : board.getSpaces()){
                args[argPos ++] = " " + ((isNull(col.get(i).getActual()))? " " : col.get(i).getActual());
            }
        }
        System.out.println("╔═════════════════════════════════════════════╗");
        System.out.println("║           🔹 Seu jogo de Sudoku atual 🔹    ║");
        System.out.println("╚══════════════════════════════════════════════╝\n");
        System.out.printf(BOARD_TEMPLATE + "\n",args);
        /*
        BOARD_TEMPLATE é uma string com placeholders %s
        String template = "%s %s %s\n%s %s %s\n";
        Object[] args = {1, 2, 3, 4, 5, 6};
        */



    }



    private static void showCurrentGame01() {
      if (isNull(board)){
        System.out.println("O jogo ainda não foi iniciado");
      }
      System.out.println("Seu jogo se encontra da seguinte forma:");

        for (int linha = 0; linha < BOARD_LIMIT; linha++) {
            for (int col = 0; col < BOARD_LIMIT; col++) {
                var space = board.getSpaces().get(linha).get(col);
                System.out.printf((space.getActual() == null ? "." : space.getActual()) + " ");

            }
            System.out.println(); // quebra de linha após cada linha
        }



    }

    private static void showGameStatus() {
        if (isNull(board)){
            System.out.println("O jogo ainda não foi iniciado");
        }

        System.out.printf("O jogo atualmente se encontra no status %s\n",board.getStatus().getLabel());

        if (board.hasErrors()){
            System.out.println("O jogo não contém erros");

        }else{
            System.out.println("O jogo não contem erros");

        }
    }

    private static void clearGame() {
        if (isNull(board)){
            System.out.println("O jogo ainda não foi iniciado");
        }
        System.out.println("Tem certeza que deseja limpar seu jogoe peder todo seu progresso?");
        String confirm = scanner.nextLine();
        while (!confirm.equalsIgnoreCase("Sim") || !confirm.equalsIgnoreCase("nao")){
            System.out.println("Informe sim ou nao");
            confirm = scanner.nextLine();
        }

        if (confirm.equalsIgnoreCase("sim")){
            board.reset();
            System.out.println("Jogo limpo com sucesso!");
        } else {
            System.out.println("Operação cancelada.");
        }



    }

    private static void finishGame() {
        if (isNull(board)){
            System.out.println("O jogo ainda não foi iniciado");
        }
        if (board.gameIsFinished()){
            System.out.println("Parabem voce finalizou o jogo");
            showCurrentGame();
            board = null;
        } else if (board.hasErrors()) {
            System.out.println("Seu jogo contem,erros,verifique seu board e ajuste-o");

        }else{
            System.out.println("Voce precisa ainda preencher algum espaco ");
        }


    }


    public static int runUntilGetValidNumber(final int min, final int max) {
        int current;

        while (true) {
            // Verifica se o próximo token é um número inteiro
            if (scanner.hasNextInt()) {
                current = scanner.nextInt();

                // Verifica se está no intervalo desejado
                if (current >= MIN_POSITION_VALUE && current <= MAX_POSITION_VALUE) {
                    scanner.nextLine(); // limpa o buffer
                    return current;
                } else {
                    System.out.printf("Número inválido! Informe um número entre %d e %d:%n", min, max);
                }
            } else {
                // Se não for número, descarta a entrada
                System.out.println("Entrada inválida! Digite apenas números.");
                scanner.nextLine(); // limpa a entrada errada
            }
        }
    }







}