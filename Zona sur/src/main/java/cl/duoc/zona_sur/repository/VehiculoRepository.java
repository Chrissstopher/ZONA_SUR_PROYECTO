package cl.duoc.zona_sur.repository;

import cl.duoc.zona_sur.model.Automovil;
import cl.duoc.zona_sur.model.Camioneta;
import cl.duoc.zona_sur.model.Cliente;
import cl.duoc.zona_sur.model.Vehiculo;
import cl.duoc.zona_sur.utils.Conexion;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class VehiculoRepository {
    private Connection coneLocal;

    public void VehiculoRepository(){

    }

    public boolean agregarVehiculo(Vehiculo v) throws SQLException {
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();
            String sql = "INSERT INTO vehiculo (patente, marca, modelo, anio, kilometraje, descripcion_servicio, mano_obra_estimada, fecha_ingreso, estado, tipo, num_puertas, transmicion, traccion, capacidad_carga, rut_cliente) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, v.getPatente());
            ps.setString(2, v.getMarca());
            ps.setString(3, v.getModelo());
            ps.setInt(4, v.getAnio());
            ps.setDouble(5, v.getKilometraje());
            ps.setString(6, v.getDescripcionServicio());
            ps.setDouble(7, v.getManoObraEstimada());
            ps.setDate(8, java.sql.Date.valueOf(v.getFechaIngreso()));
            ps.setString(9, v.getEstado());

            if (v instanceof Automovil a) {
                ps.setString(10, "Automovil");
                ps.setInt(11, a.getNumPuertas());
                ps.setString(12, a.getTransmicion());
                ps.setNull(13, Types.VARCHAR);
                ps.setNull(14, Types.DOUBLE);
            } else if (v instanceof Camioneta c) {
                ps.setString(10, "Camioneta");
                ps.setNull(11, Types.INTEGER);
                ps.setNull(12, Types.VARCHAR);
                ps.setString(13, c.getTraccion());
                ps.setDouble(14, c.getCapacidadCarga());
            }

            if (v.getCliente() != null) {
                ps.setString(15, v.getCliente().getRut());
            } else {
                ps.setNull(15, Types.VARCHAR);
            }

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

    public boolean modificarVehiculo(Vehiculo v) throws SQLException {
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();
            String sql = "UPDATE vehiculo SET marca = ?, modelo = ?, anio = ?, kilometraje = ?, descripcion_servicio = ?, mano_obra_estimada = ?, fecha_ingreso = ?, estado = ?, tipo = ?, num_puertas = ?, transmicion = ?, traccion = ?, capacidad_carga = ?, rut_cliente = ? WHERE patente = ?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, v.getMarca());
            ps.setString(2, v.getModelo());
            ps.setInt(3, v.getAnio());
            ps.setDouble(4, v.getKilometraje());
            ps.setString(5, v.getDescripcionServicio());
            ps.setDouble(6, v.getManoObraEstimada());
            ps.setDate(7, java.sql.Date.valueOf(v.getFechaIngreso()));
            ps.setString(8, v.getEstado());

            if (v instanceof Automovil a) {
                ps.setString(9, "Automovil");
                ps.setInt(10, a.getNumPuertas());
                ps.setString(11, a.getTransmicion());
                ps.setNull(12, Types.VARCHAR);
                ps.setNull(13, Types.DOUBLE);
            } else if (v instanceof Camioneta c) {
                ps.setString(9, "Camioneta");
                ps.setNull(10, Types.INTEGER);
                ps.setNull(11, Types.VARCHAR);
                ps.setString(12, c.getTraccion());
                ps.setDouble(13, c.getCapacidadCarga());
            }

            if (v.getCliente() != null) {
                ps.setString(14, v.getCliente().getRut());
            } else {
                ps.setNull(14, Types.VARCHAR);
            }

            ps.setString(15, v.getPatente());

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

    public boolean eliminarVehiculo( String patente) throws SQLException {
        boolean resp  = false;
        try {
            coneLocal = new Conexion().getCone();
            String sql = "DELETE FROM vehiculo WHERE patente = ?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1,patente);
            int i = ps.executeUpdate();
            if(i == 1){
                resp = true;
            }
        }catch (Exception ex){
            System.err.println(ex.getMessage());
        }finally {
            coneLocal.close();
        }
        return resp;
    }

    public ArrayList<Vehiculo> obtenerVehiculos() throws SQLException {
        ArrayList<Vehiculo> vehiculos =  new ArrayList<>();
        try {
            coneLocal = new Conexion().getCone();
            String sql = "SELECT * FROM vehiculo";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                Vehiculo v;
                String patente = rs.getString(1);
                String marca = rs.getString(2);
                String modelo = rs.getString(3);
                int anio = rs.getInt(4);
                double kilometraje = rs.getDouble(5);
                String descripcionServicio  = rs.getString(6);
                double manoObraEstimada = rs.getDouble(7);
                LocalDate fechaIngreso = LocalDate.parse(rs.getString(8));
                String estado = rs.getString(9);
                String tipo = rs.getString(10);
                if(tipo.equals("Automovil")){
                    int numPuertas = rs.getInt(11);
                    String transmicion = rs.getString(12);
                    v = new Automovil(patente,marca,modelo,anio,kilometraje,descripcionServicio,manoObraEstimada,fechaIngreso,estado,numPuertas,transmicion);
                }else{
                    String traccion = rs.getString(13);
                    double capacidadCarga = rs.getDouble(14);
                    v = new Camioneta(patente,marca,modelo,anio,kilometraje,descripcionServicio,manoObraEstimada,fechaIngreso,estado,traccion,capacidadCarga);
                }
                String rutCliente = rs.getString("rut_cliente");
                if (rutCliente != null) {
                    Cliente dueno = new ClienteRepository().obtenerCliente(rutCliente);
                    v.setCliente(dueno);
                }
                vehiculos.add(v);
            }
        }catch (Exception ex ){
            System.err.println(ex.getMessage());
        }finally {
            coneLocal.close();
        }
        return vehiculos;
    }

    public Vehiculo obtenerVehiculo(String patente) throws SQLException {
        Vehiculo v = null;
        try {
            coneLocal = new Conexion().getCone();
            String sql = "SELECT * FROM vehiculo WHERE patente = ?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, patente);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String marca = rs.getString(2);
                String modelo = rs.getString(3);
                int anio = rs.getInt(4);
                double kilometraje = rs.getDouble(5);
                String descripcionServicio = rs.getString(6);
                double manoObraEstimada = rs.getDouble(7);
                LocalDate fechaIngreso = LocalDate.parse(rs.getString(8));
                String estado = rs.getString(9);
                String tipo = rs.getString(10);

                if (tipo.equals("Automovil")) {
                    int numPuertas = rs.getInt(11);
                    String transmicion = rs.getString(12);
                    v = new Automovil(patente, marca, modelo, anio, kilometraje, descripcionServicio, manoObraEstimada, fechaIngreso, estado, numPuertas, transmicion);
                } else {
                    String traccion = rs.getString(13);
                    double capacidadCarga = rs.getDouble(14);
                    v = new Camioneta(patente, marca, modelo, anio, kilometraje, descripcionServicio, manoObraEstimada, fechaIngreso, estado, traccion, capacidadCarga);
                }
                String rutCliente = rs.getString("rut_cliente");
                if (rutCliente != null) {
                    Cliente dueno = new ClienteRepository().obtenerCliente(rutCliente);
                    v.setCliente(dueno);
                }
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            if (coneLocal != null) coneLocal.close();
        }
        return v;
    }

    public int contarVehiculosActivosPorTipo(String tipo) throws SQLException {
        int cantidad = 0;
        try {
            coneLocal = new Conexion().getCone();
            String sql = "SELECT COUNT(*) FROM vehiculo WHERE tipo = ? AND estado <> 'Entregado'";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, tipo);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                cantidad = rs.getInt(1);
            }
        } catch (Exception ex) {
            System.err.println("Error al contar vehículos por tipo: " + ex.getMessage());
        } finally {
            if (coneLocal != null) coneLocal.close();
        }
        return cantidad;
    }
}