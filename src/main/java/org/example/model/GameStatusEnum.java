package org.example.model;

public enum GameStatusEnum {
    NON_STARTED("Não iniciado"),
    INCOMPLETE("Incompleto"),
    COMPLETE("Concluido");

    private final String label;


    // Construtor do enum
    GameStatusEnum(String label) {
        this.label = label;
    }

    // Getter para acessar o label
    public String getLabel() {
        return label;
    }




}
