import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
	    Scanner scanner = new Scanner(System.in);
		System.out.print("Qual sistema deseja iniciar\n(A)calculadora\n(B)calculadora de notas\n(C)aprovação pro exercito ");
		char sistema = scanner.next().charAt(0);
	    System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n");
	    if(sistema == 'a'){
	        System.out.print("Digite um numero:");
	        int num1 = scanner.nextInt();
	        System.out.print("Digite outro numero:");
	        int num2 = scanner.nextInt();
	        System.out.println("Escolha a operação: + - * /");
	        char oper = scanner.next().charAt(0);
	         
	        switch(oper){
	            case '+':
	                System.out.print("O resultado é: "+(num1+num2));
	                break;
	                
	            case '-':
	                System.out.print("O resultado é: "+(num1-num2));
	                break;
	                
	            case '*':
	                System.out.print("O resultado é: "+ (num1*num2));
	                break;
	                
	            case '/':
	                System.out.print("O resultado é: " +(num1/num2));
	                break;
	                
	            default:
	            System.out.println("Opção invalida tente novamente!");
	            return;
	            
	        }  if(sistema == 'b')
	        {
	            System.out.println("Digite a primeira nota N1:");
	            double nota1 = scanner.nextDouble();
	            System.out.println("Digite a segunda nota N2:");
	            double nota2 = scanner.nextDouble();
	            double resultado=nota1+nota2;
	           if(resultado <=16){
	               System.out.println("Voce passou de N2");
	           } else{
	               
	            System.out.println("Digite a terceira nota N3:");
	            double nota3 = scanner.nextDouble();
	           }
	        }
	    }
	}
}
