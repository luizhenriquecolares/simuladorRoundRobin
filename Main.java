import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Insira a quantidade de processos: ");
        int quantidadeProcessos = SimuladorRoundRobin.lerInteiroPositivo(scanner);

        List<SimuladorRoundRobin.Processo> processos = new ArrayList<>();
        for (int i = 0; i < quantidadeProcessos; i++) {
            System.out.print("Insira o tempo de execucao do processo P" + (i + 1) + ": ");
            int tempo = SimuladorRoundRobin.lerInteiroNaoNegativo(scanner);
            processos.add(new SimuladorRoundRobin.Processo(i + 1, tempo));
        }

        System.out.print("Insira o valor do quantum: ");
        int quantum = SimuladorRoundRobin.lerInteiroPositivo(scanner);

        SimuladorRoundRobin.simular(processos, quantum);

        System.out.println("\nResumo dos processos:");
        System.out.println("---------------------------------------------------");
        System.out.println("Processo | Tempo Estimado | Retorno | Espera");
        System.out.println("---------------------------------------------------");
        for (SimuladorRoundRobin.Processo p : processos) {
            System.out.printf("P%-8d | %-14d | %-7d | %d%n",
                    p.id, p.tempoEstimado, p.tempoRetorno, p.tempoEspera);
        }
        System.out.println("---------------------------------------------------");

        scanner.close();
    }
}