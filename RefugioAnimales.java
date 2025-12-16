import java.util.*;

public class RefugioAnimales {

    // ==========================
    // Estructuras OBLIGATORIAS
    // ==========================
    static List<String> animales = new ArrayList<>();
    static Map<String, String> estadoAnimal = new HashMap<>();
    static Set<String> especies = new HashSet<>();
    static Map<String, String> animalEspecie = new HashMap<>();
    static String[] estados = {"Disponible", "Adoptado"};

    // Scanner único (evita conflictos)
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int opcion;
        do {
            mostrarMenu();

            opcion = leerEnteroEnRango("Opción: ", 1, 7);

            switch (opcion) {
                case 1 -> registrarAnimal();
                case 2 -> registrarEspecie();
                case 3 -> marcarComoAdoptado();
                case 4 -> mostrarPorEstado(estados[0]); // Disponible
                case 5 -> mostrarPorEstado(estados[1]); // Adoptado
                case 6 -> mostrarReporteGeneral();
                case 7 -> System.out.println("Saliendo... ¡Gracias por ayudar al refugio! 🐾");
            }

        } while (opcion != 7);

        scanner.close();
    }

    // ==========================
    // Menú
    // ==========================
    static void mostrarMenu() {
        System.out.println("\n=== REFUGIO DE ANIMALES ===");
        System.out.println("1. Registrar animal");
        System.out.println("2. Registrar especie");
        System.out.println("3. Marcar animal como adoptado");
        System.out.println("4. Mostrar animales disponibles");
        System.out.println("5. Mostrar animales adoptados");
        System.out.println("6. Mostrar reporte general");
        System.out.println("7. Salir");
    }

    // ==========================
    // Opción 1: Registrar animal
    // ==========================
    static void registrarAnimal() {
        if (especies.isEmpty()) {
            System.out.println("❌ No hay especies registradas. Primero registra una especie (opción 2).");
            return;
        }

        String nombreAnimal = leerTextoNoVacio("Nombre del animal: ");
        String keyAnimal = normalizarClave(nombreAnimal);

        if (existeAnimal(keyAnimal)) {
            System.out.println("❌ Ya existe un animal con ese nombre. No se permiten duplicados.");
            return;
        }

        System.out.println("Especies disponibles: " + especiesOrdenadasComoTexto());
        String especie = leerTextoNoVacio("Especie del animal: ");
        String keyEspecie = normalizarClave(especie);

        if (!existeEspecie(keyEspecie)) {
            System.out.println("❌ Especie inexistente. Debes registrar esa especie primero (opción 2).");
            return;
        }

        // Guardado (usar el nombre “bonito” como se ingresó, pero validando con clave normalizada)
        animales.add(nombreAnimal.trim());
        estadoAnimal.put(keyAnimal, estados[0]); // Disponible
        animalEspecie.put(keyAnimal, obtenerNombreEspecieOriginal(keyEspecie));

        System.out.println("✅ Animal registrado como \"Disponible\": " + nombreAnimal + " (" + animalEspecie.get(keyAnimal) + ")");
    }

    // ==========================
    // Opción 2: Registrar especie
    // ==========================
    static void registrarEspecie() {
        String especie = leerTextoNoVacio("Nombre de la especie: ");
        String keyEspecie = normalizarClave(especie);

        if (existeEspecie(keyEspecie)) {
            System.out.println("ℹ️ Esa especie ya existe. (Set evita duplicados)");
            return;
        }

        // Guardamos el nombre original (presentación)
        especies.add(especie.trim());
        System.out.println("✅ Especie registrada: " + especie.trim());
    }

    // ==========================
    // Opción 3: Adoptar animal
    // ==========================
    static void marcarComoAdoptado() {
        List<String> disponibles = obtenerAnimalesPorEstado(estados[0]);

        if (disponibles.isEmpty()) {
            System.out.println("ℹ️ No hay animales disponibles para adoptar.");
            return;
        }

        System.out.println("\nAnimales disponibles:");
        for (int i = 0; i < disponibles.size(); i++) {
            String nombre = disponibles.get(i);
            String key = normalizarClave(nombre);
            System.out.println((i + 1) + ". " + nombre + " (" + animalEspecie.get(key) + ")");
        }

        int seleccion = leerEnteroEnRango("Selecciona número para marcar como adoptado: ", 1, disponibles.size());
        String elegido = disponibles.get(seleccion - 1);
        String keyElegido = normalizarClave(elegido);

        estadoAnimal.put(keyElegido, estados[1]); // Adoptado
        System.out.println("✅ " + elegido + " fue marcado como \"Adoptado\".");
    }

    // ==========================
    // Opción 4 y 5: Mostrar por estado
    // ==========================
    static void mostrarPorEstado(String estadoBuscado) {
        List<String> lista = obtenerAnimalesPorEstado(estadoBuscado);

        System.out.println("\n=== Animales " + estadoBuscado + " ===");
        if (lista.isEmpty()) {
            System.out.println("ℹ️ No hay registros.");
            return;
        }

        for (String nombre : lista) {
            String key = normalizarClave(nombre);
            System.out.println("- " + nombre + " | " + animalEspecie.get(key));
        }
    }

    // ==========================
    // Opción 6: Reporte general
    // ==========================
    static void mostrarReporteGeneral() {
        int total = animales.size();

        long disponibles = estadoAnimal.values().stream()
                .filter(e -> e.equals(estados[0]))
                .count();

        long adoptados = estadoAnimal.values().stream()
                .filter(e -> e.equals(estados[1]))
                .count();

        System.out.println("\n=== REPORTE GENERAL ===");
        System.out.println("Total de animales: " + total);
        System.out.println("Total disponibles: " + disponibles);
        System.out.println("Total adoptados:   " + adoptados);

        System.out.println("\nNombre               | Especie             | Estado");
        System.out.println("--------------------|---------------------|----------");

        for (String nombre : animales) {
            String key = normalizarClave(nombre);
            String especie = animalEspecie.getOrDefault(key, "N/A");
            String estado = estadoAnimal.getOrDefault(key, "N/A");

            System.out.printf("%-19s | %-19s | %-8s%n", recortar(nombre, 19), recortar(especie, 19), estado);
        }
    }

    // ==========================
    // Helpers de lógica
    // ==========================
    static boolean existeAnimal(String keyAnimal) {
        return estadoAnimal.containsKey(keyAnimal); // fuente de verdad de registro
    }

    static boolean existeEspecie(String keyEspecie) {
        // Como guardamos especies en Set con texto “bonito”, verificamos por clave normalizada:
        for (String esp : especies) {
            if (normalizarClave(esp).equals(keyEspecie)) return true;
        }
        return false;
    }

    static String obtenerNombreEspecieOriginal(String keyEspecie) {
        for (String esp : especies) {
            if (normalizarClave(esp).equals(keyEspecie)) return esp;
        }
        return "N/A";
    }

    static List<String> obtenerAnimalesPorEstado(String estadoBuscado) {
        List<String> result = new ArrayList<>();
        for (String nombre : animales) {
            String key = normalizarClave(nombre);
            String estado = estadoAnimal.get(key);
            if (estadoBuscado.equals(estado)) {
                result.add(nombre);
            }
        }
        return result;
    }

    static String especiesOrdenadasComoTexto() {
        List<String> lista = new ArrayList<>(especies);
        lista.sort(String.CASE_INSENSITIVE_ORDER);
        return String.join(", ", lista);
    }

    // ==========================
    // Validaciones de entrada
    // ==========================
    static int leerEnteroEnRango(String mensaje, int min, int max) {
        while (true) {
            System.out.print(mensaje);
            String input = scanner.nextLine().trim();

            try {
                int n = Integer.parseInt(input);
                if (n < min || n > max) {
                    System.out.println("❌ Debes ingresar un número entre " + min + " y " + max + ".");
                    continue;
                }
                return n;
            } catch (NumberFormatException e) {
                System.out.println("❌ Entrada inválida. Ingresa un número.");
            }
        }
    }

    static String leerTextoNoVacio(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String txt = scanner.nextLine().trim();
            if (txt.isEmpty()) {
                System.out.println("❌ No puede estar vacío.");
                continue;
            }
            return txt;
        }
    }

    static String normalizarClave(String s) {
        return s == null ? "" : s.trim().toLowerCase();
    }

    static String recortar(String s, int max) {
        if (s == null) return "";
        s = s.trim();
        return (s.length() <= max) ? s : s.substring(0, max);
    }
}
