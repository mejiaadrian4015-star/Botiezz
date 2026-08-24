import java.util.InputMismatchException;
import java.util.Scanner;

public class GestionMain { 
    // Lista dinámica compartida para guardar todos los usuarios registrados
    private static java.util.ArrayList<Usuario> listaUsuarios = new java.util.ArrayList<>();

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        Inventario BotiEz = new Inventario();
        
        // Agregamos el usuario administrador por defecto al iniciar el programa
        listaUsuarios.add(new Usuario("admin", "1234"));

        int opcionAcceso = 0;
        boolean sesionIniciada = false;

        // =========================================================================
        // NUEVO MENÚ INTERACTIVO: REGISTRO E INICIO DE SESIÓN
        // =========================================================================
        do {
            System.out.println("=================================");
            System.out.println("        BOTICA BOTIEZ");
            System.out.println("=================================");
            System.out.println("1. Iniciar Sesión");
            System.out.println("2. Registrar Nuevo Usuario");
            System.out.println("3. Salir del Sistema");
            System.out.print("Seleccione una opción: ");

            try {
                opcionAcceso = leer.nextInt();
                leer.nextLine(); // Limpiar el buffer de entrada

                switch (opcionAcceso) {
                    case 1: // CASO: INICIAR SESIÓN
                        System.out.print("Usuario: ");
                        String userLogin = leer.nextLine();
                        System.out.print("Contraseña: ");
                        String passLogin = leer.nextLine();

                        // Buscamos en el ArrayList si algún usuario coincide con las credenciales
                        for (Usuario u : listaUsuarios) {
                            if (u.iniciarSesion(userLogin, passLogin)) {
                                sesionIniciada = true;
                                break;
                            }
                        }

                        if (sesionIniciada) {
                            System.out.println("\n¡Bienvenido a Botica Botiez!");
                        } else {
                            System.out.println("Error: Usuario o contraseña incorrectos.");
                        }
                        break;

                    case 2: // CASO: REGISTRAR TRABAJADOR
                        System.out.println("\n--- REGISTRO DE NUEVO USUARIO ---");
                        System.out.print("Ingrese nombre de usuario: ");
                        String nuevoUser = leer.nextLine();
                        System.out.print("Ingrese contraseña: ");
                        String nuevaPass = leer.nextLine();

                        // Creamos el objeto Usuario usando tu constructor original y lo guardamos
                        listaUsuarios.add(new Usuario(nuevoUser, nuevaPass));
                        System.out.println("¡Usuario '" + nuevoUser + "' registrado con éxito! Ya puede iniciar sesión.");
                        break;

                    case 3: // CASO: SALIR TOTALMENTE
                        System.out.println("Saliendo del sistema...");
                        leer.close();
                        return; // Detiene por completo la aplicación

                    default:
                        System.out.println("Opción no válida.");
                }
            } catch (InputMismatchException e) {
                System.out.println("ERROR: INGRESE UNA OPCIÓN VÁLIDA (NÚMEROS).");
                leer.nextLine(); // Limpiar el buffer por error de entrada
                opcionAcceso = 0;
            }
        } while (!sesionIniciada);
        // El programa no avanzará al inventario hasta que "sesionIniciada" sea true

        // =========================================================================
        // TU MENÚ DE INVENTARIO Y VENTAS CONTINÚA EXACTAMENTE IGUAL ABAJO
        // =========================================================================
        int opc = 0;

        do {
            System.out.println("\n--- INVENTARIO BOTIEZ ---");
            System.out.println("1. Registrar Medicamento");
            System.out.println("2. Ver Inventario");
            System.out.println("3. Buscar Medicamento");
            System.out.println("4. Realizar Venta");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opc = leer.nextInt();
                leer.nextLine(); // limpiar linea
                switch (opc) {
                    case 1: //registrar datos del medicamento
                        System.out.print("Nombre: ");
                        String nom_med = leer.nextLine();
                        System.out.print("Compuesto: ");
                        String comp_med = leer.nextLine();
                        System.out.print("Precio: ");
                        double prec_med = leer.nextDouble();
                        System.out.print("Stock: ");
                        int stk = leer.nextInt();
                        leer.nextLine();
                        
                        BotiEz.agregar(new Medicamentos(nom_med, comp_med, prec_med, stk));
                        break;

                    case 2: //mostrar medicamentos registrados
                        System.out.println("\n--- LISTA DE PRODUCTOS ---");
                        BotiEz.mostrarTodo(); 
                        break;
                    case 3: //buscar medicamentos
                        System.out.print("Ingrese ID, Nombre o Compuesto a buscar: ");
                        String criterio = leer.nextLine();
                        Inventario.buscarMed(criterio); 
                        break;
                    case 4: // NUEVA OPCIÓN DE VENTA
                        System.out.println("\n--- NUEVA VENTA ---");
                        Venta nuevaVenta = new Venta(); // Creamos la boleta
                        String continuar = "s";

                        while (continuar.equalsIgnoreCase("s")) {
                            System.out.print("Ingrese el ID del medicamento a vender: ");
                            int idVenta = leer.nextInt();

                            Medicamentos med = BotiEz.obtenerPorId(idVenta);

                            if (med != null) {
                                System.out.println("Producto seleccionado: " + med.getNombre_Med() + " (Stock actual: " + med.getStock_Med() + ")");
                                System.out.print("Ingrese la cantidad a vender: ");
                                int cantidad = leer.nextInt();
                                leer.nextLine(); 

                                if (cantidad <= med.getStock_Med()) {
                                    DetalleVenta detalle = new DetalleVenta(med, cantidad);
                                    nuevaVenta.agregarProducto(detalle);

                                    int nuevoStock = med.getStock_Med() - cantidad;
                                    med.setStock_Med(nuevoStock);

                                    System.out.println("¡Producto agregado al carrito!");
                                } else {
                                    System.out.println("Error: Stock insuficiente. No puedes vender más de lo que tienes.");
                                }
                            } else {
                                System.out.println("Error: El ID ingresado no existe.");
                                leer.nextLine();
                            }

                            System.out.print("\n¿Desea agregar otro producto a esta venta? (s/n): ");
                            continuar = leer.nextLine();
                        }

                        nuevaVenta.imprimirBoleta();
                        break;
                    case 5: //Cerrar la sesión de inventario
                        System.out.println("Saliendo del sistema...");
                        break;

                    default:
                        System.out.println("Opción no válida.");
                }
            }
            catch (InputMismatchException e){
                System.out.println("ERROR: INGRESE UNA OPCIÓN VÁLIDA");
                leer.nextLine();
                opc = 0;
            }

        } while (opc != 5);

        leer.close();
    }
}