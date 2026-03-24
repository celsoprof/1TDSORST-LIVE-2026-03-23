package br.com.fiap.variosdados;

public class Matrizes {

    public static void main(String[] args) {

        double[][] notasTurma = new double[3][4]; // [linha][coluna]

        notasTurma[0][0] = 8.9;
        notasTurma[0][1] = 4.0;
        notasTurma[0][2] = 8.9;
        notasTurma[0][3] = 1.9;

        notasTurma[1][0] = 8.9;
        notasTurma[1][1] = 6.9;
        notasTurma[1][2] = 4.9;
        notasTurma[1][3] = 6.0;

        System.out.println(notasTurma.length);
        System.out.println(notasTurma[0].length);

        for (int linha = 0 ; linha < notasTurma.length; linha++) {
            for (int coluna = 0 ; coluna < notasTurma[linha].length; coluna++) {
                System.out.println(notasTurma[linha][coluna]);
            }
        }



    }

}
