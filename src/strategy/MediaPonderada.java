package strategy;
import java.util.Map; import model.*;
public class MediaPonderada implements EstrategiaAvaliacao {
 public double calcular(Aluno aluno,Map<String,Atividade> atividades){double soma=0,pesos=0;for(var item:aluno.getNotas().entrySet()){double peso=atividades.get(item.getKey()).getPeso();soma+=item.getValue()*peso;pesos+=peso;}if(pesos==0)throw new IllegalArgumentException("Aluno sem notas.");return soma/pesos;}
}
