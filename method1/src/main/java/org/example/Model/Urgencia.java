package org.example.Model;

public enum Urgencia {
    NADA_URGENTE(1, "Nada urgente"),
    POUCO_URGENTE(2, "Pouco urgente"),
    URGENTE(3, "Urgente"),
    BASTANTE_URGENTE(4, "Bastante urgente"),
    MUITO_URGENTE(5, "Muito Urgente");

    private int nivel;
    private String descricao;

    Urgencia(int nivel, String descricao){
        this.nivel = nivel;
        this.descricao = descricao;
    }

    public String getDescricao(){
        return this.descricao;
    }

    public int getNivel(){
        return this.nivel;
    }

    public static Urgencia fromNivel(int nivel) {
        for (Urgencia u : values()) {
            if (u.getNivel() == nivel) {
                return u;
            }
        }
        throw new IllegalArgumentException("Nível de urgência inválido: " + nivel);
    }
}
