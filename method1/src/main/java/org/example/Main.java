package org.example;


import org.example.Model.Ideia;
import org.example.Model.Urgencia;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Ideia i = new Ideia("Titulo", "Descricao", Urgencia.BASTANTE_URGENTE);

        System.out.println(i);

        i.inserir();

        List<Ideia> ideais = Ideia.listar();

        for (Ideia ideia : ideais){
            System.out.println(ideia);
        }
    }
}