//O proxy aqui vai agir como intermediario ele vai guardar o nome dos arquivos , e so vai criar a imagemDisco quando o metodo exibir fro chamado.


package Proxy;
//Base do padrão Proxy
public class ImagemProxy implements Imagem {
    //Nome do arquivo da imagem
    private String nomeArquivo;

    //referencia para o objeto real
    private ImagemDisco imagemreal;

    public ImagemProxy(String nomeArquivo) {
        this.nomeArquivo = nomeArquivo;
    }

    //comportamento principal so vai criar o objeto real quando for realmente necessario.
    @Override
    public void exibir() {  
        if (imagemreal == null) {

            imagemreal = new ImagemDisco(nomeArquivo);
        }

        imagemreal.exibir();
    }
}
