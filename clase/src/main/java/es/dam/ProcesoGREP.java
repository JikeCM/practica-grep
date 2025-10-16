package es.dam;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class ProcesoGREP {
    private static final String ERROR = "Algo salio mal";
    private static final String COMANDOS = "grep PSP";
    private static final String[] FRASES = {"Me gusta PSP y JAVA",
        "PSP se programa en JAVA",
        "es un módulo de DAM",
        "y se programa de forma concurrente en PSP",
        "PSP es programación."};

    public static void main(String[] args) {
        try {
            Process proceso = Runtime.getRuntime().exec(COMANDOS);

            BufferedWriter entrada = new BufferedWriter(new OutputStreamWriter(proceso.getOutputStream()));
            BufferedReader salida = new BufferedReader(new InputStreamReader(proceso.getInputStream()));

            for (String frase : FRASES) {
                entrada.write(frase);
                entrada.newLine();
            }
            entrada.close();

            int fin = proceso.waitFor();
            if (fin == 0) {
                String salidaFrase;
                while ((salidaFrase = salida.readLine()) != null) {
                    System.out.println(salidaFrase);
                }
            } else {
                System.out.println(ERROR);
            }
        } catch (IOException | InterruptedException ex) {
            ex.printStackTrace();
        }
    }

}
