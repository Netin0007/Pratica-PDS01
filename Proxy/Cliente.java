//aqui o cliente vai usar a imagemProxu invés do objeto pesado

package Proxy;

public class Cliente {

    public static void main(String[] args) {

        //o cliente cria o Proxy não a imagem real.
        Imagem imagem = new ImagemProxy("arquivo_pesado.jpg");
        

        //a imagem real so vai ser carregada nesse momento
        imagem.exibir();
        
    }
}