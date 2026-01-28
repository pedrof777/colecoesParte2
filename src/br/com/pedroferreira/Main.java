package br.com.pedroferreira;

import java.util.Arrays;
import java.util.Scanner;

/**
 * @author Pedro Ferreira
 */

public class Main {
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);

    System.out.println("Digite os nomes dos atletas separados por virgula:");

    String nome = sc.nextLine();
    String[] nomes = nome.split(",");

    //limpa espaço em branco
    for (int i = 0; i < nomes.length; i++){
      nomes[i] = nomes[i].trim();
    }
    Arrays.sort(nomes);

    System.out.println("Nome dos atletas inscritos: ");
    for (String n : nomes){
      System.out.println(n);
    }
  }
}
