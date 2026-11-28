package model;
import java.util.*;
public class Aluno {
 private final String nome;
 private final Map<String,Double> notas = new LinkedHashMap<>();
 public Aluno(String nome){this.nome=nome;}
 public String getNome(){return nome;}
 public Map<String,Double> getNotas(){return Collections.unmodifiableMap(notas);}
 public void registrarNota(String atividade,double nota){if(!Double.isFinite(nota)||nota<0||nota>10) throw new IllegalArgumentException("Nota deve estar entre 0 e 10."); notas.put(atividade,nota);}
}
