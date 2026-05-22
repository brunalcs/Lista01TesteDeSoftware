package Questao04;

public class MicrocreditoService {

    public double calcularMontanteFinal(double rendaMensal, double tempoParticipacao) {

        // Validações
        if (rendaMensal <= 0) {
            throw new IllegalArgumentException("Renda mensal inválida.");
        }

        if (tempoParticipacao < 0) {
            throw new IllegalArgumentException("Tempo de participação inválido.");
        }

        double valorEmprestimo;
        double taxaJuros;

        // Definição do valor do empréstimo + taxa base
        if (rendaMensal <= 1000) {
            valorEmprestimo = 2000.0;
            taxaJuros = 0.01; // 1%
        }
        else if (rendaMensal <= 3000) {
            valorEmprestimo = 5000.0;
            taxaJuros = 0.015; // 1,5%
        }
        else {
            valorEmprestimo = 10000.0;
            taxaJuros = 0.02; // 2%
        }

        // Aplicação do desconto conforme tempo de participação
        if (tempoParticipacao >= 1 && tempoParticipacao <= 3) {
            taxaJuros -= 0.0025; // desconto de 0,25%
        }
        else if (tempoParticipacao > 3) {
            taxaJuros -= 0.005; // desconto de 0,50%
        }

        // Cálculo do montante final em 24 meses
        return valorEmprestimo * Math.pow((1 + taxaJuros), 24);
    }
}