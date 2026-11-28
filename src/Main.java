import java.util.Scanner; import facade.EduLearnFacade; import strategy.*;
public class Main {
 static String ler(Scanner s,String mensagem){System.out.print(mensagem);return s.nextLine();}
 static double numero(Scanner s,String mensagem){return Double.parseDouble(ler(s,mensagem).replace(',','.'));}
 public static void main(String[] args){EduLearnFacade sistema=new EduLearnFacade();try(Scanner s=new Scanner(System.in)){while(true){System.out.println("\nEduLearn Java\n1 - Cadastrar aluno\n2 - Cadastrar atividade\n3 - Registrar nota\n4 - Média aritmética\n5 - Média ponderada\n0 - Sair");if(!s.hasNextLine())break;try{switch(s.nextLine()){
 case "1": sistema.cadastrarAluno(ler(s,"Aluno: "));break;
 case "2": sistema.cadastrarAtividade(ler(s,"Atividade: "),numero(s,"Peso: "));break;
 case "3": sistema.registrarNota(ler(s,"Aluno: "),ler(s,"Atividade: "),numero(s,"Nota: "));break;
 case "4": System.out.println(sistema.consultar(ler(s,"Aluno: "),new MediaAritmetica()));continue;
 case "5": System.out.println(sistema.consultar(ler(s,"Aluno: "),new MediaPonderada()));continue;
 case "0": return; default: System.out.println("Opção inválida.");continue;
 }System.out.println("Operação realizada!");}catch(IllegalArgumentException e){System.out.println("Erro: "+e.getMessage());}}}}
}
