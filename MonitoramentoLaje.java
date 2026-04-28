import java.util.Scanner;
public class MonitoramentoLaje {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double cargaProjeto = 15.0;
        double limiteSeguranca = cargaProjeto * 0.8;

        System.out.println("--- Sistema SafeBuild: Monitoramento de Carga ---");
        System.out.println("Digite a leitura atual do sensor (kN/m²): ");
        double cargaAtual = sc.nextDouble();

        if (cargaAtual < limiteSeguranca){
            System.out.println("Status: VERDE");
            System.out.println("Decisão: Operação normal. Carga dentro dos paramêtros de segurança.");
        } else if (cargaAtual >= limiteSeguranca && cargaAtual <= cargaProjeto){
            System.out.println("Status: AMARELO (ALERTA)");
            System.out.println("Decisão: Reduzir velocidade de concretagens e evacuar pessoal não essencial.");
        } else {
            System.out.println("Status: VERMELHO (CRÍTICO)");
            System.out.println("Decisão: INTERROMPER IMEDIATAMENTE: Risco de colapso das escoras.");

            if (cargaAtual > cargaProjeto * 1.2){
                System.out.println("ALERTA ADICIONAL: Possível falha catastófrica iminente. Evacuar área total.");
            }
        }

        sc.close();
    }
}