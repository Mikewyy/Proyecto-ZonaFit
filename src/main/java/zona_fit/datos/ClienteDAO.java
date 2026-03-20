package zona_fit.datos;

import com.mysql.cj.xdevapi.Client;
import zona_fit.conexion.Conexion;
import zona_fit.dominio.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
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
            if (rs.next()){//metodo next pregunta si tenemos un regestro al leer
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
        return false;
    }

    @Override
    public boolean modificarCliente(Cliente cliente) {
        return false;
    }

    @Override
    public boolean eliminarCliente(Cliente cliente) {
        return false;
    }

    public static void main(String[] args) {
        IClienteDAO clienteDao = new ClienteDAO();

//        System.out.println("*** Listar Clientes ***");
//        var clientes = clienteDao.listarCliente();
//        clientes.forEach(System.out::println);

        System.out.println("*** Buscar cliente por ID ***");
        Cliente cliente1 = new Cliente(4);//asignamos solamente la id 1
        var encontrado = clienteDao.buscarClientePorId(cliente1);//le proporcionamos la id
        if(encontrado)
            System.out.println("Cliente encontrado: " + cliente1);
        else
            System.out.println("Cliente no encontrado ID: " + cliente1.getId());

    }


}
