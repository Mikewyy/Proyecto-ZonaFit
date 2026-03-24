package zona_fit.presentacion;

import zona_fit.datos.ClienteDAO;
import zona_fit.datos.IClienteDAO;
import zona_fit.dominio.Cliente;

import java.sql.SQLOutput;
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
        }

        return salir;
    }

    private static void agregarCliente(Cliente cliente){




    }


}
