import java.util.Scanner;

class MediaNotas {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite o nome do primeiro aluno: ");
        String aluno1 = teclado.nextLine();

        System.out.print("Digite a nota de " + aluno1 + ": ");
        double nota1 = teclado.nextDouble();
        teclado.nextLine();

        System.out.print("Digite o nome do segundo aluno: ");
        String aluno2 = teclado.nextLine();

        System.out.print("Digite a nota de " + aluno2 + ": ");
        double nota2 = teclado.nextDouble();
        teclado.nextLine();

        System.out.print("Digite o nome do terceiro aluno: ");
        String aluno3 = teclado.nextLine();

        System.out.print("Digite a nota de " + aluno3 + ": ");
        double nota3 = teclado.nextDouble();

        double media = (nota1 + nota2 + nota3) / 3;

        System.out.println("\n===== Alunos e Notas =====");
        System.out.println(aluno1 + ": " + nota1);
        System.out.println(aluno2 + ": " + nota2);
        System.out.println(aluno3 + ": " + nota3);

        System.out.println("\nA média da turma é: " + media);

        teclado.close();
    }
}