import java.io.*;

public class Main {

    public static void main(String[] args) {

        VectorHeap<Paciente> cola = new VectorHeap<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader("pacientes.txt"));
            String linea;

            while ((linea = br.readLine()) != null) {
                linea = linea.trim();
                if (linea.isEmpty()) continue;

                String[] partes = linea.split(",");
                if (partes.length < 3) continue;

                String nombre = partes[0].trim();
                String sintoma = partes[1].trim();
                String prioridad = partes[2].trim();

                Paciente paciente = new Paciente(nombre, sintoma, prioridad);
                cola.add(paciente);
            }

            br.close();

        } catch (IOException e) {
            System.out.println("No se pudo leer pacientes.txt");
            return;
        }

        System.out.println("=== Orden de Atencion (VectorHeap) ===");

        while (!cola.isEmpty()) {
            System.out.println(cola.remove());
        }
    }
}