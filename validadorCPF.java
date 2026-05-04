import java.util.Scanner;
public class validadorCPF{
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Digite seu CPF: ");
        long cpf = entrada.nextLong();
        int verificadores = (int) (cpf % 100); // Os dois ultimos digitos
        long novenumero = cpf / 100; // os numeros restantes
        int soma = 0;

        //Loop para pegar cada digito separadamente
        // resto/=10 serve para remover o digito a cada rodada
        for (long resto = novenumero, multiplicador = 10; resto > 0; resto /= 10, multiplicador--) {
            int diginum = (int) (resto % 10);
            soma += diginum * multiplicador;
        }
        int modulo = soma % 11;
        int digito1 = 11 - modulo;
        // se o primeiro digito for maior que 10 ele é igual a 0
        if (digito1 >= 10) {
            digito1 = 0;
        }
        //adiconar o digito descoberto ao cpf
        long adiciona = novenumero * 10 + digito1;// adiciona o 1º digito no CPF

        int somatwo = 0;
        for (long resto = adiciona, multiplicador = 11; resto > 0; resto /= 10, multiplicador--) {
            int diginum = (int) (resto % 10);
            somatwo += diginum * multiplicador;
        }
        int modulotwo = somatwo % 11;
        int digito2 = 11 - modulotwo;
        if (digito2 >= 10) {
            digito2 = 0;
        }
        // resultado final
        int resultado = (int) (novenumero * 100 + digito1 * 10 + digito2);

        //compara o CPF que foi feito o calculo com o do usuario
        if (resultado % 100 == verificadores) {
            System.out.println("CPF VÁLIDO!!");
        } else {
            System.out.println("CPF INVÁLIDO!!");
        }
    }
}