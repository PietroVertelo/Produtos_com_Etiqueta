package Mestre.Program;

import Mestre.entities.ImportedProduct;
import Mestre.entities.UsedProduct;
import Mestre.entities.product;
import java.util.ArrayList;
import java.util.Scanner;

public class project {
    static void main() {

        Scanner sc = new Scanner(System.in);


        System.out.println("Entre com o número de produtos: ");
        int contador = sc.nextInt();

        for (int i = 1; i <= contador; i++) {
            System.out.println("Product#" + i);

            System.out.println("Importar(c/u/i)? ");
            String imp = sc.next();

            System.out.println("Insira seu nome: ");
            String name = sc.next();

            System.out.println("Insira o preço: ");
            Double price = sc.nextDouble();

            product product = new product(name, price);

            if (imp.equalsIgnoreCase("c")){
                System.out.println(product);
            } else if (imp.equalsIgnoreCase("u")) {
                System.out.println(UsedProduct);
            }
        }
    }
}
