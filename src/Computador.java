public class Computador {
    private String processador;
    private int memoeriaRaw;
    private String placaDeVideo;
    private int armazenamentoHD;
    private String placaMae;

    public Computador() {

    }

    public Computador(String processador, int memoeriaRaw, String placaDeVideo, int armazenamentoHD, String placaMae) {
        this.processador = processador;
        this.memoeriaRaw = memoeriaRaw;
        this.placaDeVideo = placaDeVideo;
        this.armazenamentoHD = armazenamentoHD;
        this.placaMae = placaMae;
    }

    public String getProcessador() {
        return processador;
    }

    public void setProcessador(String processador) {
        this.processador = processador;
    }

    public int getMemoeriaRaw() {
        return memoeriaRaw;
    }

    public void setMemoeriaRaw(int memoeriaRaw) {
        this.memoeriaRaw = memoeriaRaw;
    }

    public String getPlacaDeVideo() {
        return placaDeVideo;
    }

    public void setPlacaDeVideo(String placaDeVideo) {
        this.placaDeVideo = placaDeVideo;
    }

    public int getArmazenamentoHD() {
        return armazenamentoHD;
    }

    public void setArmazenamentoHD(int armazenamentoHD) {
        this.armazenamentoHD = armazenamentoHD;
    }

    public String getPlacaMae() {
        return placaMae;
    }

    public void setPlacaMae(String placaMae) {
        this.placaMae = placaMae;
    }

   public void infor(){
       System.out.println("Processador: " + processador);
       System.out.println("Placa de video: " + placaDeVideo);
       System.out.println("Memoria Raw: " + memoeriaRaw);
       System.out.println("Armazenamento SSD: " + armazenamentoHD);
       System.out.println("Placa Mae: " + placaMae);
       System.out.println();
   }
}
