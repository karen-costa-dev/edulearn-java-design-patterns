package strategy;
import java.util.Map; import model.*;
public interface EstrategiaAvaliacao { double calcular(Aluno aluno,Map<String,Atividade> atividades); }
