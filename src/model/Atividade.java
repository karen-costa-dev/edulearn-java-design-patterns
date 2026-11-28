package model;
public class Atividade {
 private final String nome; private final double peso;
 public Atividade(String nome,double peso){if(!Double.isFinite(peso)||peso<=0) throw new IllegalArgumentException("Peso deve ser positivo.");this.nome=nome;this.peso=peso;}
 public String getNome(){return nome;} public double getPeso(){return peso;}
}
