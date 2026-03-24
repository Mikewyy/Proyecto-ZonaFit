package zona_fit.presentacion;

import zona_fit.datos.ClienteDAO;
import zona_fit.datos.IClienteDAO;
import zona_fit.dominio.Cliente;

import java.util.Scanner;

public class AppZonaFit{
    public static void main(String[] args) {
        zonaFit();
    }

    public static void zonaFit(){
        var salir = false;
        var consola = new Scanner(System.in);
        IClienteDAO clienteDAO = new ClienteDAO();
        System.out.println("*** APP Zona Fit ***");
        while (!salir){
            var opcion = mostrarMenu(consola);
            salir = ejecutrarOpciones(consola, opcion, clienteDAO);
        }
    }

    private static int mostrarMenu(Scanner consola){
        System.out.print("""
                Menu:
                1. Listar Cliente
                2. Buscar Cliente
                3. Agregar Cliente
                4. Modificar Cliente
                5. Eliminar Cliente
                6. Salir
                Elige una opcion:\s""");
        return Integer.parseInt(consola.nextLine());
    }

    private static boolean ejecutrarOpciones(Scanner consola, int opcion, IClienteDAO clienteDAO){
        var salir = false;
        switch (opcion){
            case 1 -> {
                System.out.println("*** Listado de clientes ***");
                var clientes = clienteDAO.listarCliente();
                clientes.forEach(System.out::println);
            }

            case 2-> {
                System.out.println("*** Buscar Cliente ***");
                System.out.print("Ingrese la id del cliente: ");
                var idCliente = Integer.parseInt(consola.nextLine());
                Cliente cliente = new Cliente(idCliente);

                boolean encontrado = clienteDAO.buscarClientePorId(cliente);
                if(encontrado)
                    System.out.println(cliente);
                else
                    System.out.println("Cliente no encontrado, ID: " + cliente.getId());
            }

            case 3 -> {
                System.out.println("*** Agregar Cliente ***");
                System.out.print("Ingrese nombre: ");
                var nombre = consola.nextLine();
                System.out.print("Ingrese apellido: ");
                var apellido = consola.nextLine();
                System.out.print("Ingrese membresia: ");
                var membresia = Integer.parseInt(consola.nextLine());
                Cliente cliente = new Cliente(nombre,apellido,membresia);

                var agregado = clienteDAO.agregarCliente(cliente);
                if(agregado)
                    System.out.println("Cliente añadido exitosamente: " + cliente);
                else
                    System.out.println("Error al añadir cliente: " + cliente);
            }

            case 4 -> {
                System.out.println("*** Modificar Cliente ***");
                System.out.print("Ingrese id del cliente a modificar: ");
                var idCliente = Integer.parseInt(consola.nextLine());
                System.out.print("Ingrese nuevo nombre: ");
                var nombre = consola.nextLine();
                System.out.print("Ingrese nuevo apellido: ");
                var apellido = consola.nextLine();
                System.out.print("Ingrese nueva membresia: ");
                var membresia = Integer.parseInt(consola.nextLine());
                Cliente cliente = new Cliente(idCliente,nombre,apellido,membresia);

                var modificado = clienteDAO.modificarCliente(cliente);
                if(modificado)
                    System.out.println("Cliente modificado correctamente: " + cliente);
                else
                    System.out.println("Error al modificar cliente: " + cliente);

            }

            case 5 -> {
                System.out.println("*** Eliminar Cliente ***");
                System.out.print("Ingrese id del cliente a eliminar: ");
                var idCliente = Integer.parseInt(consola.nextLine());

                Cliente cliente = new Cliente(idCliente);
                var eliminado = clienteDAO.eliminarCliente(cliente);
                if(eliminado)
                    System.out.println("Cliente eliminado correctamente: " + cliente);
                else
                    System.out.println("Error al eliminar cliente: " + cliente);
            }

            case 6 -> {
                System.out.println("Gracias por usar nuestra aplicacion :)");
                salir = true;
            }
            default -> System.out.println("Opcion invalida: " + opcion);
        }

        return salir;
    }
}
