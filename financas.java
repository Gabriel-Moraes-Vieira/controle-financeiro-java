import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Locale;
import java.util.MissingFormatArgumentException;
import java.util.Scanner;


abstract class Lancamento {

    protected String descricao;
    protected  double valor;

    public Lancamento(String descricao, double valor){
        this.descricao = descricao;
        this.valor = valor;
    }

    public double getValor(){
        return valor;
    }

    public abstract double calcularSaldo();
    public abstract String formatarTexto();
    public abstract String paraCSV();

}

class Ganho extends Lancamento{
    public Ganho(String descricao, double valor){
        super(descricao, valor);
    }

    @Override
    public double calcularSaldo(){
        return +valor;
    }

    @Override 
    public String formatarTexto(){
        return String.format("[+] %-20s | R$ %10.2f\n", descricao, valor);
    }

    @Override
    public String paraCSV(){
        return "Ganho" + descricao + ";" + valor;
    }
}

class Despesa extends Lancamento{
    public Despesa(String descricao, double valor){
        super(descricao, valor);
    }

    @Override 
    public double calcularSaldo(){
        return -valor;
    }

    @Override
    public String formatarTexto(){
        return String.format("[-] %-20s | R$ %10.2f\n", descricao, valor);
    }

    @Override 
    public String paraCSV(){
        return "Despesa" + descricao + ";" + valor;
    }

}

public class financas {
    public static void main(String args[]){

        ArrayList<Lancamento> lancamento = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int opcao = -1;

        System.out.println("\n===================Sistemas de finanças===================\n");
        do {
            try {
                System.out.println("\n1 - Adicionar entrada\n2 - Adicionar saída\n0 - Sair\n");
                System.out.print("Sua opção: ");
                opcao = sc.nextInt();
                sc.nextLine();

                switch (opcao) {
                    case 1:
                        System.out.print("Digite o valor da entrada R$");
                        Double entrada = sc.nextDouble();
                        sc.nextLine();

                        if (entrada <= 0) {
                            System.out.println("Erro. Digite um número maior que 0");
                        }else{
                            System.out.print("Digite o nome da entrada: ");
                            String item = sc.nextLine();

                            lancamento.add(new Ganho(item, entrada));
                            System.out.println("Adicionado com sucesso!\n");
                        }
                        break;
                    case 2:
                        System.out.print("Digite o valor da saída R$");
                        Double saida = sc.nextDouble();
                        sc.nextLine();

                        if (saida <= 0) {
                            System.out.println("Erro. Digite um número maior que 0");
                        }else{
                            System.out.print("Digite o nome da saída: ");
                            String item = sc.nextLine();

                            lancamento.add(new Despesa(item, saida));
                            System.out.println("Adicionado com sucesso!\n");
                        }
                        break;
                    case 3:

                        if (lancamento.isEmpty()) {
                            System.out.println("Erro. A lista está vazia.");
                        }else{
                            double saldo = 0;
                            System.out.println("\n===================Extrato===================\n");
                            for (Lancamento item : lancamento) {
                                System.out.print(item.formatarTexto());
                                saldo += item.calcularSaldo();
                            }
                            System.out.printf("Saldo atual: R$%.2f\n\n", saldo);
                        }

                        break;
                    case 4:
                        System.out.println("");
                        break;
                    case 0:
                        System.out.println("Saindo do programa");
                        break;
                
                    default:
                        break;
                }
                
            } catch (InputMismatchException e) {
                System.out.println("Erro. Digite um número");
                sc.nextLine();
            }
        } while (opcao != 0);
        
            
        

        
    }
    
}
