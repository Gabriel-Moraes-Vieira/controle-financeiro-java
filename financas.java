import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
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
        return String.format("%s R$.2f", descricao, valor);
    }

    @Override
    public String paraCSV(){
        return "Ganho" + descricao + ";" + valor;
    }
}

class Despesas extends Lancamento{
    public Despesas(String descricao, double valor){
        super(descricao, valor);
    }

    @Override 
    public double calcularSaldo(){
        return -valor;
    }

    @Override
    public String formatarTexto(){
        return String.format("%s R$.2f", descricao, valor);
    }

    @Override 
    public String paraCSV(){
        return "Despesa" + descricao + ";" + valor;
    }

}

public class financas {
    public static void main(String args[]){

        ArrayList<Lancamento> lancamento = new ArrayList<>();

    }
    
}
