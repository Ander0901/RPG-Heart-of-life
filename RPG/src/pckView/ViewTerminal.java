package pckView;

import java.util.Scanner;

import pckInterfaces.IView;

public class ViewTerminal implements IView {

    private Scanner scanner;

    public ViewTerminal() {
        scanner = new Scanner(System.in);
    }

    @Override
    public void mostrarTexto(String texto) {
        System.out.println(texto);
    }

    @Override
    public void mostrarLinha() {
        System.out.println("--------------------------------------------------");
    }

    @Override
    public void mostrarTitulo(String titulo) {
        mostrarLinha();
        System.out.println(titulo);
        mostrarLinha();
    }

    @Override
    public void mostrarOpcao(int numero, String texto) {
        System.out.println(numero + " - " + texto);
    }

    @Override
    public int lerOpcao() {
        System.out.print("\nEscolha: ");

        while (!scanner.hasNextInt()) {
            System.out.println("Digite apenas números.");
            scanner.next();
            System.out.print("Escolha: ");
        }

        int opcao = scanner.nextInt();
        scanner.nextLine();

        return opcao;
    }

    @Override
    public String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine();
    }

    @Override
    public int lerInteiro(String mensagem) {
        System.out.print(mensagem);

        while (!scanner.hasNextInt()) {
            System.out.println("Digite apenas números.");
            scanner.next();
            System.out.print(mensagem);
        }

        int valor = scanner.nextInt();
        scanner.nextLine();

        return valor;
    }

    @Override
    public void pausar() {
        System.out.println("\nPressione ENTER para continuar...");
        scanner.nextLine();
    }

    @Override
    public void limparTela() {
        for (int i = 0; i < 35; i++) {
            System.out.println();
        }
    }

    public void mostrarStatus(
            String nome,
            int vidaAtual,
            int vidaMaxima,
            int manaAtual,
            int manaMaxima,
            int nivel,
            int experiencia
    ) {
        mostrarLinha();
        System.out.println("STATUS");
        mostrarLinha();
        System.out.println("Nome: " + nome);
        System.out.println("Nível: " + nivel);
        System.out.println("XP: " + experiencia);
        System.out.println("Vida: " + vidaAtual + "/" + vidaMaxima);
        System.out.println("Mana: " + manaAtual + "/" + manaMaxima);
        mostrarLinha();
    }

    @Override
    public void fechar() {
        scanner.close();
    }
}
