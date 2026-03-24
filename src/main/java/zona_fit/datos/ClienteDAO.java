package zona_fit.datos;

import com.mysql.cj.xdevapi.Client;
import zona_fit.conexion.Conexion;
import zona_fit.dominio.Cliente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import static zona_fit.conexion.Conexion.getConexion;

public class ClienteDAO implements IClienteDAO{

    @Override
    public List<Cliente> listarCliente() {
        List<Cliente> clientes = new ArrayList<>();
        //Nos prepara la sentencia sql
        PreparedStatement ps;
        ResultSet rs;
        Connection con = getConexion();
        var sql = "SELECT * FROM cliente ORDER BY id";
        try {
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();//ejecutamos la sentencia sql
            //iteramos registros, por cada registro iterado creamos un cliente, si ya no tiene mas registros
            //finaliza el ciclo while
            while (rs.next()){
                var cliente = new Cliente();
                //asignamos los valores de la db al cliente
                cliente.setId(rs.getInt("id"));
                cliente.setNombre(rs.getString("nombre"));
                cliente.setApellido(rs.getString("apellido"));
                cliente.setMembresia(rs.getInt("membresia"));
                clientes.add(cliente);
            }
        } catch (Exception e) {
            System.out.println("Error al listar clientes: " + e.getMessage());
        }
        finally {
            //se recomienda cerrar el metodo
            try {
                con.close();
            }catch (Exception e){
                System.out.println("Error al correr la conexion: " + e.getMessage());
            }

        }
        return clientes;
    }

    @Override
    public boolean buscarClientePorId(Cliente cliente) {//boolean para saber si encontramos o no
        PreparedStatement ps;
        ResultSet rs;
        Connection con = getConexion();
        var sql = "SELECT * FROM cliente WHERE id = ?";
        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, cliente.getId());
            rs = ps.executeQuery();
            if (rs.next()){//metodo next pregunta si tenemos un registro al leer
                //llenamos cada uno de los campos del registro que recuperamos
                cliente.setNombre(rs.getString("nombre"));
                cliente.setApellido(rs.getString("apellido"));
                cliente.setMembresia(rs.getInt("membresia"));
                return true; // si encontramos el registro
            }
        } catch (Exception e) {
            System.out.println("Error al buscar cliente por ID: " + e.getMessage());
        }finally {
            try {
                con.close();
            } catch (Exception e) {
                System.out.println("Error al cerrar la conexion: " +e.getMessage());
            }
        }
        return false;//en caso de que no encontremos el registro
    }

    @Override
    public boolean agregarCliente(Cliente cliente) {
        PreparedStatement ps;
        //ResultSet rs; ResultSet solo cuando recuperamos informacion
        Connection con = getConexion();
        var sql = "INSERT INTO cliente (nombre, apellido, membresia) VALUES (?, ?, ?)";
        try {
            ps = con.prepareStatement(sql);
            //añadimos los valores del cliente
            ps.setString(1,cliente.getNombre());
            ps.setString(2,cliente.getApellido());
            ps.setInt(3,cliente.getMembresia());
            ps.execute();//ejecutamos nuestra sentencia
            return true;
        } catch (Exception e) {
            System.out.println("Error al añadir el cliente: " + e.getMessage());
        }finally {
            try {
                con.close();
            }catch (Exception e){
                System.out.println("Error al cerrar conexcion: " + e.getMessage());
            }
        }
        return false;
    }

    @Override
    public boolean modificarCliente(Cliente cliente) {
        PreparedStatement ps;
        Connection con = getConexion();
        var sql = "UPDATE cliente SET nombre = ?, apellido = ?, membresia = ?" +
                " WHERE id = ?";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1,cliente.getNombre());
            ps.setString(2,cliente.getApellido());
            ps.setInt(3,cliente.getMembresia());
            ps.setInt(4,cliente.getId());
            ps.execute();
            return true;
        } catch (Exception e) {
            System.out.println("Error al modificar el cliente: " + e.getMessage());
        }finally {
            try {
                con.close();
            } catch (SQLException e) {
                System.out.println("Error al cerrar la conexion: " + e.getMessage());
            }
        }
        return false;
    }

    @Override
    public boolean eliminarCliente(Cliente cliente) {
        PreparedStatement ps;
        Connection con = getConexion();
        var sql = "DELETE FROM cliente WHERE id = ?";
        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, cliente.getId());
            ps.execute();//se ejecuta
            return true;
        } catch (Exception e) {
            System.out.println("Error al eliminar el cliente: " + e.getMessage());
        }finally {
            try {
                con.close();
            }catch (Exception e){
                System.out.println("Error al cerrar conexion");
            }
        }




        return false;
    }

    public static void main(String[] args) {
        IClienteDAO clienteDao = new ClienteDAO();

//        System.out.println("*** Buscar cliente por ID ***");
//        Cliente cliente1 = new Cliente(4);//asignamos solamente la id 1
//        var encontrado = clienteDao.buscarClientePorId(cliente1);//le proporcionamos la id
//        if(encontrado)
//            System.out.println("Cliente encontrado: " + cliente1);
//        else
//            System.out.println("Cliente no encontrado ID: " + cliente1.getId());


//        System.out.println("*** Agregar Cliente ***");
//        Cliente cliente2 = new Cliente("Thaiz","Gonzales",503);
//        var agregar = clienteDao.agregarCliente(cliente2);
//        if (agregar)
//            System.out.println("Cliente añadido exitosamente: " + cliente2);
//        else
//            System.out.println("Error al agregar el cliente " + cliente2.getId());


        System.out.println("*** Listar Clientes ***");
        var clientes = clienteDao.listarCliente();
        clientes.forEach(System.out::println);


//        System.out.println("*** Modificar Cliente ***");
//        Cliente cliente3 = new Cliente(2,"Pepe","Zambrano",430);
//        var modificar = clienteDao.modificarCliente(cliente3);
//        if (modificar)
//            System.out.println("Cliente añadido exitosamente: " + cliente3);
//        else
//            System.out.println("Error al agregar el cliente " + cliente3.getId());


        System.out.println("*** Eliminar Cliente ***");
        Cliente cliente4 = new Cliente(7);
        var eliminar = clienteDao.eliminarCliente(cliente4);
        if(eliminar)
            System.out.println("Se elimino correctamente el cliente: " + cliente4);
        else
            System.out.println("No se encontro el cliente, ID: " + cliente4.getId());




    }




}
