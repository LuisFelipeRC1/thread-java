import java.util.Scanner;

public class MainResizador {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║  REDIMENSIONADOR DE IMAGENS v1.0      ║");
        System.out.println("║  Reduz 35% da resolução original      ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        System.out.print("📁 Digite o caminho da pasta com imagens: ");
        String caminhoPasta = scanner.nextLine().trim();

        System.out.print("💾 Digite o caminho da pasta de saída: ");
        String caminhoSaida = scanner.nextLine().trim();

        System.out.println("\n⏳ Iniciando redimensionamento...\n");
        ResizadorImagens.redimensionarPasta(caminhoPasta, caminhoSaida);

        scanner.close();
    }
}
