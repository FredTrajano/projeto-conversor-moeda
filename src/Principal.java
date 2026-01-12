import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.IOException;
import java.math.BigDecimal;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {

        ConsultaCambio consulta = new ConsultaCambio();

        var opcao = 0;
        double valor = 0.0;
        var cambio1 = "";
        var cambio2 = "";

        Scanner leituraOpcao = new Scanner(System.in);
        Scanner leituraValor = new Scanner(System.in);

        while (opcao != 7) {
            System.out.println("""
                    
                    *****************************************
                    SEJA BEM-VINDO/A AO CONVERSOR DE MOEDAS
                    1) Dólar =>> Peso Argentino
                    2) Peso Argentino =>> Dólar
                    3) Dólar =>> Real Brasileiro
                    4) Real Brasileiro =>> Dólar
                    5) Dólar =>> Peso Colombiano
                    6) Peso Colombiano =>> Dólar
                    7) Sair
                    *****************************************
                    
                    Escolha uma opção válida:""");

            opcao = leituraOpcao.nextInt();

            //USD : Dolar Americano
            //ARS : Peso Argentino
            //BRL : Real Brasileiro
            //COP : Peso Colombiano

            switch (opcao) {
                case 1 -> {cambio1 = "USD";cambio2 = "ARS";}
                case 2 -> {cambio1 = "ARS";cambio2 = "USD";}
                case 3 -> {cambio1 = "USD";cambio2 = "BRL";}
                case 4 -> {cambio1 = "BRL";cambio2 = "USD";}
                case 5 -> {cambio1 = "USD";cambio2 = "COP";}
                case 6 -> {cambio1 = "COP";cambio2 = "USD";}
                case 7 -> {
                    System.out.println("Saindo..");
                }
                default -> {
                    System.out.println("Opção inválida!");
                    continue;
                }
            }

            if (opcao != 7) {
                System.out.println("Digite o valor que deseja converter:");
                valor = leituraValor.nextDouble();

                try {
                    double retorno = consulta.buscaCambio(cambio1, cambio2, valor);

                    BigDecimal resultado = BigDecimal.valueOf(retorno);

                    System.out.println("Valor " + valor + " [" + cambio1 + "] corresponde ao valor final de =>>> " + resultado + " [" + cambio2 + "]");
//                    System.out.println(retorno);
                } catch (RuntimeException e){
                    System.out.println(e.getMessage());
                }
            }

//            opcao = 0;
//            valor = 0;

        }

    }
}