package cl.duoc.zona_sur.repository;

import cl.duoc.zona_sur.model.Cliente;
import cl.duoc.zona_sur.utils.Conexion;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import cl.duoc.zona_sur.model.Cliente;
import cl.duoc.zona_sur.utils.Conexion;
import com.sun.source.tree.UsesTree;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

    public class ClienteRepository {
        private Connection coneLocal;

        public ClienteRepository() {
        }

        public boolean agregarCliente(Cliente c) throws SQLException {
            boolean resp = false;
            try {
                coneLocal = new Conexion().getCone();
                String sql = "INSERT INTO cliente (rut, nombre_completo, telefono, correo_electronico) VALUES (?, ?, ?, ?)";
                PreparedStatement ps = coneLocal.prepareStatement(sql);
                ps.setString(1, c.getRut());
                ps.setString(2, c.getNombreCompleto());
                ps.setInt(3, c.getTelefono());
                ps.setString(4, c.getCorreoElectronico());

               int i = ps.executeUpdate();
               if(i == 1){
                   resp = true;
               }
            } catch (Exception ex) {
                System.err.println(ex.getMessage());
            } finally {
                coneLocal.close();
            }
            return resp;
        }

        public boolean modificarCliente(Cliente c) throws SQLException {
            boolean resp = false;
            try {
                coneLocal = new Conexion().getCone();
                String sql = "UPDATE cliente SET nombre_completo = ?, telefono = ?, correo_electronico = ? WHERE rut = ?";
                PreparedStatement ps = coneLocal.prepareStatement(sql);
                ps.setString(1, c.getNombreCompleto());
                ps.setInt(2, c.getTelefono());
                ps.setString(3, c.getCorreoElectronico());
                ps.setString(4, c.getRut());

                int i = ps.executeUpdate();
                if(i == 1){
                    resp = true;
                }
            } catch (Exception ex) {
                System.err.println(ex.getMessage());
            } finally {
                coneLocal.close();
            }
            return resp;
        }

        public boolean eliminarCliente(String rut) throws SQLException {
            boolean resp = false;
            try {
                coneLocal = new Conexion().getCone();
                String sql = "DELETE FROM cliente WHERE rut = ?";
                PreparedStatement ps = coneLocal.prepareStatement(sql);
                ps.setString(1, rut);

                if (ps.executeUpdate() == 1) {
                    resp = true;
                }
            } catch (Exception ex) {
                System.err.println(ex.getMessage());
            } finally {
                coneLocal.close();
            }
            return resp;
        }

        public ArrayList<Cliente> obtenerClientes() throws SQLException {
            ArrayList<Cliente> clientes = new ArrayList<>();
            try {
                coneLocal = new Conexion().getCone();
                String sql = "SELECT * FROM cliente";
                PreparedStatement ps = coneLocal.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();

                while (rs.next()) {
                    Cliente c = new Cliente(
                            rs.getString("rut"),
                            rs.getString("nombre_completo"),
                            rs.getInt("telefono"),
                            rs.getString("correo_electronico")
                    );
                    clientes.add(c);
                }
            } catch (Exception ex) {
                System.err.println(ex.getMessage());
            } finally {
                coneLocal.close();
            }
            return clientes;
        }


        public Cliente obtenerCliente(String rut) throws SQLException {
            Cliente c = null;
            try {
                coneLocal = new Conexion().getCone();
                String sql = "SELECT * FROM cliente WHERE rut = ?";
                PreparedStatement ps = coneLocal.prepareStatement(sql);
                ps.setString(1, rut);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    c = new Cliente(
                            rs.getString("rut"),
                            rs.getString("nombre_completo"),
                            rs.getInt("telefono"),
                            rs.getString("correo_electronico")
                    );
                }
            } catch (Exception ex) {
                System.err.println(ex.getMessage());
            } finally {
                coneLocal.close();
            }
            return c;
        }

        public int contarVehiculosPorCliente(String rutCliente) throws SQLException {
            int total = 0;
            try {
                coneLocal = new Conexion().getCone();
                String sql = "SELECT COUNT(*) FROM vehiculo WHERE rut_cliente = ?";  // COUNT : Para contar los vehiculos que tenga el cliente
                PreparedStatement ps = coneLocal.prepareStatement(sql);
                ps.setString(1, rutCliente);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    total = rs.getInt(1);
                }
            } catch (Exception ex) {
                System.err.println(ex.getMessage());
            } finally {
                coneLocal.close();
            }
            return total;
        }
    }

