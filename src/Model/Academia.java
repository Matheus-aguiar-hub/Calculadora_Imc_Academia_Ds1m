package Model;

import java.util.Scanner;

public class Academia {
    String nomeDoAluno;
    Double pesoDoAluno;
    Double alturaDoAluno;
    Double resultadoDaConta;



    public void obterdados(){
        Scanner leitor= new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        nomeDoAluno = leitor.nextLine();

        System.out.print("Digite seu peso: ");
        pesoDoAluno = leitor.nextDouble();

        System.out.print("Digite sua altura: ");
        alturaDoAluno = leitor.nextDouble();

        calcularDados();
    }

    public void calcularDados(){
        resultadoDaConta = pesoDoAluno / (alturaDoAluno * alturaDoAluno) ;
        exibirResultados();
    }

    public void exibirResultados(){
        Scanner leitor = new Scanner(System.in);
        System.out.println("--------------------------------------");
        System.out.println("*** CALCULADORA DE IMC ***");
        System.out.println("--------------------------------------");
        System.out.println("Digite o nome do aluno: " + nomeDoAluno);
        System.out.println("Digite o peso (Em Kg): " + pesoDoAluno);
        System.out.println("Digite a altura (Em metros): " + alturaDoAluno);
        System.out.println("-- RESULTADO --");
        System.out.println("Aluno: " + nomeDoAluno);
        System.out.print("IMC Calculado: ");
        System.out.println(String.format("%.2f", resultadoDaConta));
        System.out.print("Status: ");
        if (resultadoDaConta <18.5) {
            System.out.println("Abaixo do peso");
        } else if (resultadoDaConta >=18.5 && resultadoDaConta <25.0){
            System.out.println("Peso Ideal (Parabéns)");
        } else if (resultadoDaConta >=25.0 && resultadoDaConta <29.0){
            System.out.println("Levemente acima do peso");
        } else if (resultadoDaConta >=30.0 && resultadoDaConta <35.0){
            System.out.println("Obesidade grau |");
        } else if (resultadoDaConta >=35.0 && resultadoDaConta <40.0){
            System.out.println("Obesidade grau || (severa)");
        } else if (resultadoDaConta >=40.0) {
            System.out.println("Obesidade grau ||| (mórbida)");
            System.out.println("------------------------------");
        }
        {
    }
}
    }
