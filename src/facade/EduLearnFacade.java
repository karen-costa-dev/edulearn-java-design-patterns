package facade;
import model.*; import singleton.*; import strategy.*;
public class EduLearnFacade {
 private final BancoDeDados banco=BancoDeDados.getInstancia();
 private String validar(String nome){nome=nome.trim();if(nome.isEmpty())throw new IllegalArgumentException("Nome obrigatório.");return nome;}
 public void cadastrarAluno(String nome){nome=validar(nome);if(banco.getAlunos().putIfAbsent(nome,new Aluno(nome))!=null)throw new IllegalArgumentException("Aluno já cadastrado.");}
 public void cadastrarAtividade(String nome,double peso){nome=validar(nome);if(banco.getAtividades().putIfAbsent(nome,new Atividade(nome,peso))!=null)throw new IllegalArgumentException("Atividade já cadastrada.");}
 private Aluno buscar(String nome){Aluno aluno=banco.getAlunos().get(nome.trim());if(aluno==null)throw new IllegalArgumentException("Aluno não encontrado.");return aluno;}
 public void registrarNota(String aluno,String atividade,double nota){atividade=atividade.trim();if(!banco.getAtividades().containsKey(atividade))throw new IllegalArgumentException("Atividade não encontrada.");buscar(aluno).registrarNota(atividade,nota);}
 public String consultar(String nome,EstrategiaAvaliacao estrategia){Aluno aluno=buscar(nome);return String.format("%s | Notas: %s | Média: %.2f",aluno.getNome(),aluno.getNotas(),estrategia.calcular(aluno,banco.getAtividades()));}
}
