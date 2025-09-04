import java.util.*;

public class SimuladorRoundRobin {

    static class Processo {
        int id;
        int tempoEstimado;   // tempo previsto de execução
        int tempoRestante;   // tempo que ainda falta executar
        int tempoTermino;    // momento em que terminou (tempo absoluto)
        int tempoEspera;     // tempo total de espera
        int tempoRetorno;    // tempo do ciclo de vida (turnaround)

        Processo(int id, int tempoEstimado) {
            this.id = id;
            this.tempoEstimado = tempoEstimado;
            this.tempoRestante = tempoEstimado;
        }
    }

    static void simular(List<Processo> processos, int quantum) {
        LinkedList<Integer> fila = new LinkedList<>();
        for (int i = 0; i < processos.size(); i++) fila.add(i);

        int tempoAtual = 0;

        while (!fila.isEmpty()) {
            int indice = fila.removeFirst();
            Processo proc = processos.get(indice);

            if (proc.tempoRestante == 0) continue; // proteção

            int execucao = Math.min(quantum, proc.tempoRestante);
            proc.tempoRestante -= execucao;
            tempoAtual += execucao;

            if (proc.tempoRestante == 0) {
                proc.tempoTermino = tempoAtual;
                proc.tempoRetorno = proc.tempoTermino; // chegada = 0
                proc.tempoEspera = proc.tempoRetorno - proc.tempoEstimado;
            } else {
                fila.addLast(indice);
            }
        }
    }

    static int lerInteiroPositivo(Scanner scanner) {
        while (true) {
            if (scanner.hasNextInt()) {
                int v = scanner.nextInt();
                if (v > 0) return v;
            } else {
                scanner.next();
            }
            System.out.print("Valor inválido. Digite um inteiro positivo: ");
        }
    }

    static int lerInteiroNaoNegativo(Scanner scanner) {
        while (true) {
            if (scanner.hasNextInt()) {
                int v = scanner.nextInt();
                if (v >= 0) return v;
            } else {
                scanner.next();
            }
            System.out.print("Valor inválido. Digite um inteiro (>=0): ");
        }
    }
}