package secretariaEscolar;

import java.util.Scanner;
import java.util.Locale;
import java.util.InputMismatchException;//importação para o erro de digitação
public class SecretariaEscolar{
    
  //Metodo utilitario para ler e validar a nota do aluno 
  public static double lerNota(Scanner entrada){
      double nota = -1;
      while(nota < 0 || nota > 10){
          System.out.print("Digite a nota de (0 a 10): ");
          String valor = entrada.nextLine();
          
          //Trata ponto e virgula
          valor = valor.replace(",", ".");
          
          try{
              nota = Double.parseDouble(valor);
              if(nota < 0 || nota > 10){
                 System.out.println("Erro: A nota deve estar entre 0 e 10.");
              }
          }catch(NumberFormatException e){
              System.out.println("Erro: Digite um número válido.");
              nota = -1; //atribui -1 a nota para que o loop continue em caso de erro
          }
      }
      return nota;
  }
  
  public static void main(String[] args) {
      
    Scanner entrada = new Scanner(System.in).useLocale(Locale.forLanguageTag("pt-BR"));
    
    int tentativa = 0;
    while(true){
    System.out.println("====================================");
	System.out.println("     SECRETARIA / ÁREA DE LOGIN");
	System.out.println("====================================\n");    
    System.out.print("Digite o seu usuario: ");
    String usuario = entrada.nextLine();
    
    int senha = 0;
    Boolean senhaValida = true;
    
    System.out.print("Digite a sua senha: ");
    
    try{
        senha = entrada.nextInt();
        entrada.nextLine();
    }catch(InputMismatchException e){
        System.out.println("Erro: A senha deve conter apenas números.");
        entrada.nextLine();
        senhaValida = false;
    }   
    
    
    if(senhaValida && usuario.equals("professor") && senha == 12345){
       System.out.println("ACESSO PERMITIDO!");
       break; //encerra a tentativa de login ao acertar usuario e senha
    }else{
        System.out.println("ACESSO NEGADO!");
        System.out.println("Usuario ou senha invalido.");
    
    }
    tentativa++;
    
    if(tentativa == 3){
        System.out.print("Você errou 3 vezes a tentativa de login.");
        
        // for para realizar a contagem regressiva da espera
        for(int i = 10; i > 0; i--){
            try{
                // O \r faz o cursor voltar ao início da linha e reescrever o texto
                System.out.print("\rAguarde " + i + " segundos para tentar novamente... ");
                Thread.sleep(1000);
            }catch(InterruptedException ex){
                System.out.println("Ocorreu um erro na contagem.");
            }
        }
        System.out.println("\n\nVocê já pode tentar novamente.\n");
        tentativa = 0;
    }else{
        System.out.println("Restam " + (3 - tentativa) + " tentativas.\n");
    }
    }
    
    //array para armazenar cadastro de alunos 
    String[] nomes = new String[3];
    String[] presencas = new String[3];
    double[] notas = new double[3];
    System.out.println();
    System.out.println("====================================");
    System.out.println("     ÁREA DE CADASTRO DE ALUNOS     ");
    
    for(int i = 0; i < 3; i++){
        System.out.println("====================================");
        System.out.println("\nCadastro do aluno " + (i + 1));
        System.out.print("Nome do aluno: ");
        nomes[i] = entrada.nextLine();
        
        //validação da presença
        do{
            System.out.print("Presença (S = Sim / N = Não): ");
            presencas[i] = entrada.nextLine().trim().toUpperCase();
            if(!presencas[i].equals("S") && !presencas[i].equals("N")){
                System.out.println("Digite apenas S ou N!");
            }
        }while(!presencas[i].equals("S") && !presencas[i].equals("N"));
        
        notas[i] = lerNota(entrada);
        System.out.println("Dados registrados com sucesso!");
       
    }
    
    //relatório de saída
    System.out.println();
    System.out.println("====================================");
    System.out.println("         RELATÓRIO DA TURMA         ");
    
    for(int i = 0; i < 3; i++){
    
        System.out.println("====================================");
        System.out.println();
        System.out.println("Aluno: " + nomes[i]);
        System.out.println("Presença: " + (presencas[i].equals("S") ? "Presente" : "Ausente"));
        System.out.printf("Nota: %.2f%n", notas[i]);
        
        //regra de negócio Aprovado vs Atenção
        if(notas[i] >= 7 && presencas[i].equals("S")){
            System.out.println("Situação: Aprovado");
            System.out.println();
        }else{
            System.out.println("Situação: Atenção");
            System.out.println();
        }
    }
    //finalização do sistema
    
    System.out.println("====================================");
    System.out.println("Seus registros foram realizados com sucesso.");
    System.out.println("Obrigado por utilizar nosso sistema!");
    System.out.println("Encerrando sistema!");
    
    
    entrada.close();
  }
} 
