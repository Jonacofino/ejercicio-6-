import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        CatalogoDispositivos catalogo = new CatalogoDispositivos();
        
        catalogo.inicializarCatalogo();
        
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;
        
        while (opcion != 5) {
            mostrarMenu();
            
            System.out.print("Ingrese su opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); 
            
            System.out.println();
            
            procesarOpcion(opcion, catalogo, scanner);
            
            if (opcion != 5) {
                System.out.println("\nPresione ENTER para continuar...");
                scanner.nextLine();
            }
        }
        
        scanner.close();
    }
    
    private static void procesarOpcion(int opcion, CatalogoDispositivos catalogo, Scanner scanner) {
        if (opcion == 1) {
            catalogo.listarTodos();
            return;
        }
        
        if (opcion == 2) {
            System.out.print("Ingrese el ID del dispositivo: ");
            String id = scanner.nextLine();
            catalogo.buscarPorId(id);
            return;
        }
        
        if (opcion == 3) {
            System.out.print("Ingrese el nombre (o parte del nombre): ");
            String nombre = scanner.nextLine();
            catalogo.buscarPorNombre(nombre);
            return;
        }
        
        if (opcion == 4) {
            catalogo.ordenarPorConsumo();
            return;
        }
        
        if (opcion == 5) {
            System.out.println("Saliendo del sistema");
            return;
        }
        
        System.out.println("✗ Opción inválida. Intente nuevamente.");
    }
    
    private static void mostrarMenu() {
        System.out.println("Sistema de gestión de dispositivos");
        System.out.println();
        System.out.println("1. Listar todos los dispositivos");
        System.out.println("2. Buscar dispositivo por ID");
        System.out.println("3. Buscar dispositivo por nombre");
        System.out.println("4. Ordenar por consumo eléctrico");
        System.out.println("5. Salir");
        System.out.println();
    }
}