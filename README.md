# EduLearn Java
Sistema educacional de terminal desenvolvido para praticar Design Patterns no desafio da DIO.

## Padrões
- Singleton: uma instância do armazenamento em memória.
- Strategy: cálculo de média aritmética ou ponderada das notas registradas.
- Facade: interface simplificada para cadastro, notas e consultas.

## Executar
Requer JDK 17 ou superior. No terminal, na raiz do projeto:

```bash
javac -encoding UTF-8 -d out -sourcepath src src/Main.java
java -cp out Main
```

Cadastre um aluno, duas atividades com pesos positivos, registre notas de 0 a 10 e consulte as médias. Os dados são temporários e desaparecem ao encerrar. Nesta versão, nomes são identificadores únicos e atividades sem nota não entram na média.

## Referências
- https://github.com/digitalinnovationone/lab-padroes-projeto-java
- https://github.com/digitalinnovationone/lab-padroes-projeto-spring
