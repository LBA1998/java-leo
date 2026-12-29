package org.shiftaudit.creadorRutas;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/*

- Comprobar nombreArchivo esta en blanco o es null
- Quitar cualquier espacio antes o despues nombreArchivo
- Creamos la ruta base, la hacemos absoluta y la normalizamos
- Cresmos nombreArchivo como ruta
- Juntamos la ruta baso con la ruta de archivo y la normalizamos
- Comprobamos que rutaFinal comience con ruta base, lleve a un archivo legal, y que el archivo sea leible

 */
public class CreadorRutas {

    String nombreArchivo;

    public CreadorRutas(String nombreArchivo){
        this.nombreArchivo = limpiadorNombreArchivo(nombreArchivo);
    }

    private String limpiadorNombreArchivo(String nombreArchivo) {

        // Comprobamos si es null o contiene espacios en blanco
        if ((nombreArchivo == null) || nombreArchivo.isBlank()) {
            throw new IllegalArgumentException("Nombre de archivo no permitido.");
        }

        // retornamos el nombre de archivo sin espacios en blanco al principio y al final
        return nombreArchivo.strip();
    }

    private Path crearRuta(String nombreArchivoLimpio) throws IOException {
        // De ruta relativa obtenemos la ruta en disco y quitamos . y ..
        Path rutaBase = Path.of("../shift-audit/csvs").toAbsolutePath().normalize();

        // Creamos del nombre del archivo una ruta
        Path nombreArchivo = Path.of(nombreArchivoLimpio);

        // Creamos la ruta final
        Path rutaFinal = rutaBase.resolve(nombreArchivo).normalize();

        return esValida(rutaFinal, rutaBase);
    }
    
    private Path esValida(Path rutaFinal, Path rutaBase) throws IOException {
        // Comprobamos que la ruta final empieza con la ruta base
        if (!rutaFinal.startsWith(rutaBase)) {
            throw new SecurityException("La ruta final esta corrupta");
        }

        // Comprobar que la ruta final de a un archivo valido
        if (!Files.isRegularFile(rutaFinal)) {
            throw new IOException("La ruta no apunta a un archivo valido");
        }

        // Comprobamos que el archivo de la ruta sea legible
        if (!Files.isReadable(rutaFinal)) {
            throw new IOException("El archivo no se puede leer");
        }

        return rutaFinal;
    }
}
