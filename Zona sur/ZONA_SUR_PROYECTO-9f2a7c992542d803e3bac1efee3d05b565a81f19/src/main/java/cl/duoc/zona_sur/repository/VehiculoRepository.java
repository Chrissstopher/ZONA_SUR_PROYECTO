package cl.duoc.zona_sur.repository;

import cl.duoc.zona_sur.model.Automovil;
import cl.duoc.zona_sur.model.Camioneta;
import cl.duoc.zona_sur.model.Vehiculo;
import cl.duoc.zona_sur.utils.Conexion;

import java.io.PrintWriter;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class VehiculoRepository {
    private Connection coneLocal;

    public void VehiculoRepository(){

    }

    public boolean agregarVehiculo(Vehiculo v ) throws SQLException {
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();
            String sql = "INSERT INTO vehiculo VALUES "; // hasta aca llegue
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1,v.getMarca());
            ps.setString(2,v.getModelo());
            ps.setInt(3,v.getAnio());
            ps.setDouble(4,v.getKilometraje());
            ps.setDouble(5,v.getManoObraEstimada());
            ps.setDate(6, java.sql.Date.valueOf(v.getFechaIngreso()));
            ps.setString(7,v.getEstado());

            if(v instanceof Automovil a){
                ps.setString(8,"Automovil");
                ps.setInt(9,a.getNumPuertas());
                ps.setString(10,a.getTransmicion());
                ps.setNull(11,Types.VARCHAR);
                ps.setNull(12,Types.DOUBLE);

            }else if (v instanceof Camioneta c ){
                ps.setString(8,"Camioneta");
                ps.setNull(9, Types.INTEGER);
                ps.setNull(10,Types.VARCHAR);
                ps.setString(11,c.getTraccion());
                ps.setDouble(12,c.getCapacidadCarga());

            }

            int i = ps.executeUpdate();
            if(i == 1 ){
                resp = true;
            }


        }catch (Exception ex){
            System.err.println(ex.getMessage());
        }finally {
            coneLocal.close();
        }
        return resp;
    }

    public boolean modificarVehiculo(Vehiculo v ) throws SQLException {
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();
            String sql = "UPDATE vehiculo SET marca = ? , modelo = ? , anio = ? , kilometraje = ?, mano_obra_estimada = ?, fecha_ingreso = ? , estado = ? , num_puertas = ? , transmicion = ? , traccion = ? , capacidad_carga = ? WHERE patente = ? "; // falta rellenarlo
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1,v.getMarca());
            ps.setString(2,v.getModelo());
            ps.setInt(3,v.getAnio());
            ps.setDouble(4,v.getKilometraje());
            ps.setDouble(5,v.getManoObraEstimada());
            ps.setDate(6, java.sql.Date.valueOf(v.getFechaIngreso()));
            ps.setString(7,v.getEstado());

            if(v instanceof Automovil a){
                ps.setString(8,"Automovil");
                ps.setInt(9,a.getNumPuertas());
                ps.setString(10,a.getTransmicion());
                ps.setNull(11,Types.VARCHAR);
                ps.setNull(12,Types.DOUBLE);

            }else if (v instanceof Camioneta c ){
                ps.setString(8,"Camioneta");
                ps.setNull(9, Types.INTEGER);
                ps.setNull(10,Types.VARCHAR);
                ps.setString(11,c.getTraccion());
                ps.setDouble(12,c.getCapacidadCarga());

            }
            ps.setString(1, v.getPatente()); //no quiere tomar el 13 asi que esta mal esto

            int i = ps.executeUpdate();
            if(i == 1 ){
                resp = true;
            }


        }catch (Exception ex){
            System.err.println(ex.getMessage());
        }finally {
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
                vehiculos.add(v);

            }

        }catch (Exception ex ){
            System.err.println(ex.getMessage());
        }finally {
            coneLocal.close();
        }
        return vehiculos;
    }

    public Vehiculo obtenerVehiculo(String marca) throws SQLException {
        Vehiculo v = null;
        try {
            coneLocal = new Conexion().getCone();
            String sql = "SELECT * FROM vehiculo WHERE marca = ?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1,marca);
            ResultSet rs = ps.getResultSet();
            while (rs.next()){



            }
        }catch (Exception ex){
            System.err.println(ex.getMessage());
        }finally {
            coneLocal.close();
        }
        return v;
    }
}