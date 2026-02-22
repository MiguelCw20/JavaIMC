import java.util.Scanner;
public class imc {

    public static void main(String[] args) {
        System.out.println("======Calculadora IMC=====");
         Scanner scanner = new Scanner(System.in);
        // Entrada de dados do usuário para peso e altura: 

         
         System.out.print("Digite o peso (kg): ");
         double peso = scanner.nextDouble();
         
        
         System.out.print("Digite a altura (m): ");
         double altura = scanner.nextDouble();

        //formula do imc: peso / (altura * altura)
         double imc = peso / (altura * altura);
         System.out.printf("Seu IMC é: %.2f%n", imc);
        
        //classificação do imc:
        if (imc < 18.5){
            System.out.println("abaixo do peso");
        }else if (imc < 24.9) {
            System.out.println("peso ideal/normal");
            
        }else if (imc < 30.0) {
            System.out.println("sobrepeso");
        }else if (imc < 34.9){
            System.out.println("obesidade nivel 1");
        }else if (imc < 39.9){
            System.out.println("obesidade nivel 2");
        }else{
            System.out.println("obesidade nivel 3");
        }
 scanner.close();
 
 
 
 
 
 
 
 
 
 
 
 
 
        }
}
