import com.orientacaoaobjetos.entity.Carro;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Vamos adicionar os carros disponíveis em sua loja: ");
        System.out.println("Quantos carros goataria de adicionar?");
        int quantia = sc.nextInt();

        if (quantia > 50 || quantia < 1) {
            System.out.println("Quantia inválida, capacidade de 1 a 50 carros!!");
        } else {
            Carro[] carros = new Carro[quantia];

            for (int i = 0; i < carros.length; i++) {
                carros[i] = new Carro();
                sc.nextLine();
                System.out.println("Qual a marca do carro: " + i);
                carros[i].marca = sc.nextLine();
                System.out.println("Qual o modelo do carro: " + i);
                carros[i].modelo = sc.nextLine();
                System.out.println("Qual o valor do carro: " + i);
                carros[i].valor = sc.nextDouble();
                Carro.quantiaCriada++;
            }



        System.out.println("Foram criados " +Carro.quantiaCriada + " carros ao total");
        for(int i = 0; i < carros.length; i++) {
            System.out.println("Marca: " + carros[i].marca + "\nModelo: " + carros[i].modelo + "\nValor: " + carros[i].valor);

        }
        System.out.println("O valor total dos carros é de: ");
        double valorTotal = 0;
        for(int i = 0; i < carros.length; i++) {
            valorTotal += carros[i].valor;
        }
            System.out.println(valorTotal);




    }
}
}



