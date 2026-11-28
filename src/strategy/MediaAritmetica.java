package strategy;
import java.util.Map; import model.*;
public class MediaAritmetica implements EstrategiaAvaliacao {
 public double calcular(Aluno aluno,Map<String,Atividade> atividades){return aluno.getNotas().values().stream().mapToDouble(Double::doubleValue).average().orElseThrow(()->new IllegalArgumentException("Aluno sem notas."));}
}
