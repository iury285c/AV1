import java.util.Scanner;

public class Main {
    public static void main(String[] args)  {
        try {
            Scanner scanner = new Scanner(System.in);
            Computador[] computadores = new Computador[4];

            for (int i = 0; i < 2; i++) {
                System.out.println("Digite os dados do Computador " + (i + 1) + ":");
                computadores[i] = new Computador();

                System.out.println("Processador: ");
                computadores[i].setProcessador(scanner.nextLine());
                System.out.println("Placa de Video: ");
                computadores[i].setPlacaDeVideo(scanner.nextLine());
                System.out.println("Memoria Raw (GB): ");
                computadores[i].setMemoeriaRaw(Integer.parseInt(scanner.nextLine()));
                System.out.println("Armazenamento SSD (GB): ");
                computadores[i].setArmazenamentoHD(Integer.parseInt(scanner.nextLine()));
                System.out.println("Placa Mae: ");
                computadores[i].setPlacaMae(scanner.nextLine());
            }

            for (int i = 2; i < 4; i++) {
                System.out.println("Digite os dados do Computador " + (i + 1) + ":");
                System.out.println("Processador: ");
                String processador = scanner.nextLine();
                System.out.println("Placa de Video: ");
                String placaDeVideo = scanner.nextLine();
                System.out.println("Memoria Raw (GB): ");
                int memoriaRaw = Integer.parseInt(scanner.nextLine());
                System.out.println("Armazenamento SSD (GB): ");
                int armazenamentoSSD = Integer.parseInt(scanner.nextLine());
                System.out.println("Placa Mae: ");
                String placaMae = scanner.nextLine();
                computadores[i] = new Computador(processador, memoriaRaw, placaDeVideo, armazenamentoSSD, placaMae);
            }
            System.out.println("\n---- EXIBIR DADOS ----");
            for (int i = 0; i < 4; i++) {
                System.out.println("\n COMPUTADOR " + (i + 1) + ":");
                computadores[i].infor();
            }
            scanner.close();
        }catch (Exception e){
            System.out.println("Erro Indentificado: " + e.getMessage());
        }

    }
}