import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.awt.Image;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ResizadorImagens {

    private static final int NUM_THREADS = 4;
    private static final double REDUCTION = 0.35;  // 35% reduction

    public static BufferedImage resizeImage(BufferedImage originalImage, int targetWidth, int targetHeight) throws IOException {
        Image resultingImage = originalImage.getScaledInstance(targetWidth, targetHeight, Image.SCALE_DEFAULT);
        BufferedImage outputImage = new BufferedImage(targetWidth, targetHeight, BufferedImage.TYPE_INT_RGB);
        outputImage.getGraphics().drawImage(resultingImage, 0, 0, null);
        return outputImage;
    }

    public static void redimensionarPasta(String caminhoPasta, String caminhoSaida) {
        File pasta = new File(caminhoPasta);

        if (!pasta.isDirectory()) {
            System.out.println("❌ Caminho não é uma pasta válida!");
            return;
        }

        File[] imagens = pasta.listFiles((dir, name) -> 
            name.toLowerCase().matches(".*\\.(jpg|jpeg|png|bmp|gif)$")
        );

        if (imagens == null || imagens.length == 0) {
            System.out.println("❌ Nenhuma imagem encontrada na pasta!");
            return;
        }

        System.out.println("✅ " + imagens.length + " imagens encontradas");
        System.out.println("🔄 Usando " + NUM_THREADS + " threads para redimensionar...\n");

        ExecutorService executor = Executors.newFixedThreadPool(NUM_THREADS);

        // Cria pasta de saída se não existir
        File pastaOutput = new File(caminhoSaida);
        if (!pastaOutput.exists()) {
            pastaOutput.mkdirs();
        }

        // Submete cada imagem para processamento
        for (File imagem : imagens) {
            executor.submit(() -> processarImagem(imagem, caminhoSaida));
        }

        executor.shutdown();
        try {
            executor.awaitTermination(1, TimeUnit.HOURS);
            System.out.println("\n✅ Todas as imagens foram processadas!");
        } catch (InterruptedException e) {
            System.out.println("❌ Erro ao aguardar conclusão: " + e.getMessage());
            Thread.currentThread().interrupt();
        }
    }

    private static void processarImagem(File arquivo, String caminhoSaida) {
        try {
            // Lê imagem original
            BufferedImage imagemOriginal = ImageIO.read(arquivo);
            int larguraOriginal = imagemOriginal.getWidth();
            int alturaOriginal = imagemOriginal.getHeight();

            // Calcula nova resolução (35% menos = 65% da original)
            int novaLargura = (int) (larguraOriginal * (1 - REDUCTION));
            int novaAltura = (int) (alturaOriginal * (1 - REDUCTION));

            System.out.println(Thread.currentThread().getName() + " processando: " + arquivo.getName());
            System.out.println("  Original: " + larguraOriginal + "x" + alturaOriginal + 
                             " → Novo: " + novaLargura + "x" + novaAltura);

            // Redimensiona
            BufferedImage imagemRedimensionada = resizeImage(imagemOriginal, novaLargura, novaAltura);

            // Salva com prefixo "resized_"
            String nomeArquivo = "resized_" + arquivo.getName();
            File arquivoSaida = new File(caminhoSaida + File.separator + nomeArquivo);
            String extensao = nomeArquivo.substring(nomeArquivo.lastIndexOf(".") + 1);

            ImageIO.write(imagemRedimensionada, extensao, arquivoSaida);
            System.out.println("  ✅ Salvo: " + arquivoSaida.getAbsolutePath() + "\n");

        } catch (IOException e) {
            System.out.println("  ❌ Erro ao processar " + arquivo.getName() + ": " + e.getMessage() + "\n");
        }
    }
}
