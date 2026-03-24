package br.com.fiap.variosdados;

import br.com.fiap.variosdados.model.Aluno;

import java.util.Scanner;

public class Vetores {

    public static void main(String[] args) {

        Aluno[] alunos2 = {
                new Aluno("Roberto", "1111", "Games"),
                new Aluno("Yasmin", "222", "ADS"),
                new Aluno("Luciana", "1222111", "ADS"),
        };

        System.out.println(alunos2[0].getMatricula());

        double[] notas = { 8.5, 7.6, 9.8, 10.0, 6.9, 3.8, 4.4 };

        System.out.println(notas[0]);

        notas[0] = 8.8;
        notas[1] = 9.3;
        //notas[7] = 8.7; Extrapomos o tamanho do array

        System.out.println(notas[0]);

        // calcular a média das notas
        double media = (notas[0] + notas[1] + notas[2] + notas[3]) / 4;

        double media2 = 0.0;
        System.out.println("MEDIA2: " + media2);

        for (double nota : notas) {
            System.out.println("Nota atual: " + nota);
            media2 += nota;
        }

        media2 = media2 / notas.length;

        System.out.println("MEDIA2: " + media2);
        System.out.println();
        System.out.println("-----------------------------");
        System.out.println();

        Scanner leitor = new Scanner(System.in);

        System.out.println("Tam. notas: " + notas.length);

        System.out.print("Quantas frutas vamos cadastrar? ");
        int quantidadeDeFrutas = leitor.nextInt();

        String[] frutas = new String[quantidadeDeFrutas];
        System.out.println("Tam. frutas: " + frutas.length);

        leitor.nextLine();

        for (int i = 0; i < frutas.length; i++) {
            System.out.print("Digite o nome da fruta " + (i + 1) + ": ");
            frutas[i] = leitor.nextLine();
        }


        // FOR EACH -> PARA CADA FRUTA NA LISTA (:) DE FRUTAS
        for (String fruta : frutas) {
            System.out.println(fruta);
        }

        Aluno aluno = new Aluno();
        aluno.setNome("Maria");
        aluno.setMatricula("123");
        aluno.setCurso("ADS");

        Aluno aluno1 = new Aluno();
        aluno1.setNome("Pedro");
        aluno1.setMatricula("456");
        aluno1.setCurso("Games");

        Aluno aluno2 = new Aluno();
        aluno2.setNome("Bruna");
        aluno2.setMatricula("789");
        aluno2.setCurso("Redes");

        //Aluno[] alunos = { aluno, aluno1, aluno2 };
        Aluno[] alunos = new Aluno[3];
        alunos[0] = aluno;
        alunos[1] = aluno1;
        alunos[2] = aluno2;

        // Nome do curso da Bruna
        System.out.println(alunos[2].getCurso());

        for (Aluno student : alunos){
            System.out.println(student.getNome());
            System.out.println(student.getMatricula());
            System.out.println(student.getCurso());
            System.out.println("---------------------");
        }

    }

}
