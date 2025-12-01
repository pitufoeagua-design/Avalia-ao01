import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[] notas = new double[8];

        // Entrada das notas
        for (int i = 0; i < 8; i++) {
            System.out.print("Digite a nota do " + (i + 1) + "º bimestre: ");
            notas[i] = sc.nextDouble();
        }

        // Médias bimestrais
        double media1Bimestre = notas[0];
        double media2Bimestre = notas[1];
        double media3Bimestre = notas[2];
        double media4Bimestre = notas[3];
        double media5Bimestre = notas[4];
        double media6Bimestre = notas[5];
        double media7Bimestre = notas[6];
        double media8Bimestre = notas[7];

        // Médias semestrais
        double media1Semestre = (notas[0] + notas[1] + notas[2] + notas[3]) / 4;
        double media2Semestre = (notas[4] + notas[5] + notas[6] + notas[7]) / 4;

        // Média final
        double mediaFinal = (media1Semestre + media2Semestre) / 2;

        // Saída formatada
        System.out.println("\n--- RESULTADOS ---");
        System.out.println("1º Bimestre: " + notas[0]);
        System.out.println("2º Bimestre: " + notas[1]);
        System.out.println("1º Semestre: " + media1Semestre);
        System.out.println("---------------------------");
        System.out.println("3º Bimestre: " + notas[2]);
        System.out.println("4º Bimestre: " + notas[3]);
        System.out.println("2º Semestre: " + media2Semestre);
        System.out.println("---------------------------");
        System.out.println("Média Final: " + mediaFinal);

        sc.close();
    }
}