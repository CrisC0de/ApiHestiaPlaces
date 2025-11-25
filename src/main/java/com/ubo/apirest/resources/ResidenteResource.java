package com.ubo.apirest.resources;

import com.ubo.apirest.db.Conexion;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.json.JSONObject;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import com.ubo.apirest.model.Residente;

@Path("/residentes") 
public class ResidenteResource {

    @GET
    @Path("/listar-completo")
    @Produces(MediaType.APPLICATION_JSON)
    public Response obtenerResidentesCompletos() {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        List<JSONObject> listaResidentes = new ArrayList<>();

  
        String sql = "SELECT r.Id_Residente, p.Id_Rut, p.Nombre, p.Apaterno, p.Amaterno, "
                   + "p.Numero_contacto_p, p.Correo_electronico_p, r.Tipo_de_contrato, r.Id_departamento "
                   + "FROM residentes r "
                   + "JOIN persona p ON r.Id_Rut = p.Id_Rut";

        try {
            con = new Conexion().getConexion();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                JSONObject residente = new JSONObject();
                
                residente.put("idResidente", rs.getInt("Id_Residente"));
                residente.put("rut", rs.getString("Id_Rut"));
                
                String nombreCompleto = rs.getString("Nombre") + " " + rs.getString("Apaterno");
                residente.put("nombreCompleto", nombreCompleto);
                
                residente.put("nombre", rs.getString("Nombre"));
                residente.put("apaterno", rs.getString("Apaterno"));
                residente.put("amaterno", rs.getString("Amaterno"));
                residente.put("contacto", rs.getString("Numero_contacto_p"));
                residente.put("email", rs.getString("Correo_electronico_p"));
                residente.put("tipoContrato", rs.getString("Tipo_de_contrato"));
                residente.put("idDepartamento", rs.getInt("Id_departamento"));

                listaResidentes.add(residente);
            }

            return Response.ok(listaResidentes.toString()).build();

        } catch (Exception e) {
            e.printStackTrace();
            JSONObject error = new JSONObject();
            error.put("error", "Error al consultar residentes: " + e.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(error.toString()).build();
        } finally {
            try { if (rs != null) rs.close(); if (ps != null) ps.close(); if (con != null) con.close(); } catch (Exception ex) {}
        }
    }
    @PUT
    @Path("/actualizar") 
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response actualizarResidente(Residente residente) {
        Connection con = null;
        PreparedStatement ps = null;
        JSONObject json = new JSONObject();

        String sqlResidente = "UPDATE residentes SET Tipo_de_contrato = ?, Id_departamento = ? WHERE Id_Rut = ?";

        try {
            con = new Conexion().getConexion();
            ps = con.prepareStatement(sqlResidente);

            ps.setString(1, residente.getTipoContrato());
            ps.setInt(2, residente.getIdDepartamento());
            
            ps.setString(3, residente.getIdRut()); 

            int filasAfectadas = ps.executeUpdate();

            if (filasAfectadas > 0) {
                json.put("mensaje", "Residente actualizado correctamente");
                return Response.ok(json.toString()).build();
            } else {
                json.put("mensaje", "No se encontró el RUT especificado");
                return Response.status(Response.Status.NOT_FOUND).entity(json.toString()).build();
            }

        } catch (Exception e) {
            e.printStackTrace();
            json.put("error", "Error al actualizar: " + e.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(json.toString()).build();
        } finally {
            try { if (ps != null) ps.close(); if (con != null) con.close(); } catch (Exception ex) {}
        }
    }
    
    
    
    
}