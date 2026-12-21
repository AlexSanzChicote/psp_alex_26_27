import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;

public class ValidadorLicencias {

    public static final int LONGITUD_LICENCIA = 32;
    private final Path rutaFichero;
    private final Set<String> licenciasValidas;

    public ValidadorLicencias(String nombreFichero) {
        this.rutaFichero = Path.of(nombreFichero);
        this.licenciasValidas = new HashSet<>();
    }

    public void cargarLicencias() throws IOException {
        licenciasValidas.clear();

        if (!Files.exists(rutaFichero)) {
            throw new IOException("No se encuentra el fichero de licencias: " + rutaFichero.toAbsolutePath());
        }

        for (String linea : Files.readAllLines(rutaFichero, StandardCharsets.UTF_8)) {
            String licencia = linea.trim();
            if (!licencia.isEmpty() && !licencia.startsWith("#")) {
                licenciasValidas.add(licencia);
            }
        }
    }

    public boolean esValida(String licencia) {
        if (licencia == null) {
            return false;
        }

        String limpia = licencia.trim();
        if (limpia.length() != LONGITUD_LICENCIA) {
            return false;
        }

        return licenciasValidas.contains(limpia);
    }
}