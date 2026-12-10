import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class DadosRobo {

    private static String statusRobo = "Aguardando cenario";
    private static String statusPrograma = "Habilitado";
    private static String statusComunicacao = "Online";
    private static String statusCamera = "Processando";

    private static int pecasTotal     = 0;
    private static int pecasVermelhas = 0;
    private static int pecasVerdes    = 0;
    private static int pecasAzuis     = 0;

    private static double tempoCiclo = 0;
    private static double taxaAcerto = 0;
    private static double oee = 0;
    private static double disponibilidade = 0;

    private static List<String> logs = new ArrayList<>();
    private static boolean emEmergencia = false;

    private static int cenario = 0;
    private static String nomeCenario = "Nenhum";
    private static Random r = new Random();

    static {
        adicionarLog("Sistema iniciado");
        adicionarLog("Camera conectada");
        adicionarLog("CLP online");
        adicionarLog("Escolha um cenario para iniciar");
    }

    public static void adicionarLog(String msg) {
        String hora = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        logs.add(0, hora + " - " + msg);
        if (logs.size() > 50) logs.remove(logs.size() - 1);
    }

    public static List<String> getLogs() { return logs; }

    public static void iniciarCenario(int numero) {
        if (numero < 1 || numero > 3) return;

        cenario = numero;
        emEmergencia = false;
        statusPrograma = "Habilitado";
        statusComunicacao = "Online";
        statusCamera = "Processando";
        pecasTotal = 0;
        pecasVermelhas = 0;
        pecasVerdes = 0;
        pecasAzuis = 0;

        if (numero == 1) nomeCenario = "Producao Normal";
        else if (numero == 2) nomeCenario = "Alta Demanda";
        else nomeCenario = "Falhas na Celula";

        statusRobo = "Rampa 1 em execucao";
        adicionarLog("Cenario iniciado: " + nomeCenario);
    }

    public static void simularAtualizacao() {
        if (emEmergencia || cenario == 0) return;

        int novas;
        if (cenario == 1) {
            novas = r.nextInt(3);
            tempoCiclo = sortear(3.8, 4.8);
            taxaAcerto = sortear(96.0, 100.0);
            oee = sortear(82.0, 90.0);
            disponibilidade = sortear(90.0, 95.0);
        } else if (cenario == 2) {
            novas = 2 + r.nextInt(3);
            tempoCiclo = sortear(2.5, 3.3);
            taxaAcerto = sortear(92.0, 97.0);
            oee = sortear(88.0, 95.0);
            disponibilidade = sortear(85.0, 92.0);
        } else {
            novas = r.nextInt(2);
            tempoCiclo = sortear(5.5, 8.0);
            taxaAcerto = sortear(75.0, 90.0);
            oee = sortear(50.0, 70.0);
            disponibilidade = sortear(60.0, 80.0);
            simularFalhas();
            if (emEmergencia) return;
        }

        for (int i = 0; i < novas; i++) {
            separarPeca();
        }

        if (cenario == 2 && r.nextInt(10) == 0) {
            adicionarLog("Fila de pecas acima do normal");
        }
    }

    private static void separarPeca() {
        pecasTotal++;
        int tipo = r.nextInt(3);
        if (tipo == 0) {
            pecasVermelhas++;
            statusRobo = "Rampa 1 em execucao";
            adicionarLog("Peca vermelha separada na rampa 1");
        } else if (tipo == 1) {
            pecasVerdes++;
            statusRobo = "Rampa 2 em execucao";
            adicionarLog("Peca verde separada na rampa 2");
        } else {
            pecasAzuis++;
            statusRobo = "Rampa 3 em execucao";
            adicionarLog("Peca azul separada na rampa 3");
        }
    }

    private static void simularFalhas() {
        int sorteio = r.nextInt(30);

        if (sorteio < 3) {
            adicionarLog("ALERTA: peca rejeitada - cor nao identificada");
        } else if (sorteio < 5) {
            if (statusComunicacao.equals("Online")) {
                statusComunicacao = "Instavel";
                adicionarLog("ALERTA: comunicacao com o CLP instavel");
            } else {
                statusComunicacao = "Online";
                adicionarLog("Comunicacao com o CLP normalizada");
            }
        } else if (sorteio < 7) {
            if (statusCamera.equals("Processando")) {
                statusCamera = "Falha na leitura";
                adicionarLog("ALERTA: falha na leitura da camera");
            } else {
                statusCamera = "Processando";
                adicionarLog("Camera voltou a processar");
            }
        } else if (sorteio == 7) {
            adicionarLog("ALERTA: obstrucao detectada na esteira");
            acionarEmergencia();
        }
    }

    private static double sortear(double min, double max) {
        return Math.round((min + r.nextDouble() * (max - min)) * 10.0) / 10.0;
    }

    public static int    getPecasTotal()       { return pecasTotal; }
    public static int    getPecasVermelhas()   { return pecasVermelhas; }
    public static int    getPecasVerdes()      { return pecasVerdes; }
    public static int    getPecasAzuis()       { return pecasAzuis; }
    public static double getTempoCiclo()       { return tempoCiclo; }
    public static double getTaxaAcerto()       { return taxaAcerto; }
    public static double getOee()              { return oee; }
    public static double getDisponibilidade()  { return disponibilidade; }
    public static String getStatusRobo()       { return statusRobo; }
    public static String getStatusPrograma()   { return statusPrograma; }
    public static String getStatusComunicacao(){ return statusComunicacao; }
    public static String getStatusCamera()     { return statusCamera; }
    public static boolean isEmEmergencia()     { return emEmergencia; }
    public static int    getCenario()          { return cenario; }
    public static String getNomeCenario()      { return nomeCenario; }

    public static void acionarEmergencia() {
        emEmergencia = true;
        statusRobo = "PARADA DE EMERGENCIA";
        statusPrograma = "Desabilitado";
        adicionarLog("EMERGENCIA ACIONADA");
    }

    public static void liberarEmergencia() {
        emEmergencia = false;
        statusRobo = "Aguardando reinicio";
        statusPrograma = "Habilitado";
        adicionarLog("Emergencia liberada");
    }
}
