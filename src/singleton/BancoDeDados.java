package singleton;
import java.util.*; import model.*;
public final class BancoDeDados {
 private static final BancoDeDados INSTANCIA=new BancoDeDados();
 private final Map<String,Aluno> alunos=new LinkedHashMap<>();
 private final Map<String,Atividade> atividades=new LinkedHashMap<>();
 private BancoDeDados(){} public static BancoDeDados getInstancia(){return INSTANCIA;}
 public Map<String,Aluno> getAlunos(){return alunos;} public Map<String,Atividade> getAtividades(){return atividades;}
}
