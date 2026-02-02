package Proxy;
public class ImagemDisco implements Imagem {
    
    private String nomeArquivo;

    public ImagemDisco(String nomeArquivo) {
        this.nomeArquivo = nomeArquivo;
        carregarDoDisco(nomeArquivo);
    }

    private void carregarDoDisco(String nomeArquivo) {
        System.out.println("Carregando " + nomeArquivo + " do disco... (Operação Pesada)");
        
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void exibir() {
        System.out.println("Exibindo imagem: " + nomeArquivo);
    }
}