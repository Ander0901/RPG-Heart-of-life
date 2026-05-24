package pckInterfaces;

public interface IView {

    void mostrarTexto(String texto);
    void mostrarLinha();
    void mostrarTitulo(String titulo);
    void mostrarOpcao(int numero, String texto);
    int lerOpcao();
    String lerTexto(String mensagem);
    int lerInteiro(String mensagem);
    void pausar();
    void limparTela();
    void fechar();
}
