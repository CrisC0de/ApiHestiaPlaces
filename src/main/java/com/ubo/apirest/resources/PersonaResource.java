package com.ubo.apirest.resources;

import com.ubo.apirest.db.Conexion;
import com.ubo.apirest.model.Persona;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.json.JSONObject;
import java.sql.Connection;
import java.sql.PreparedStatement;

@Path("/personas")
public class PersonaResource {

    @POST
    @Path("/guardar")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response guardarPersona(Persona persona) {
        JSONObject json = new JSONObject();
        Connection con = null;
        PreparedStatement ps = null;


        String sqlPersona = "INSERT INTO persona (Id_Rut, Nombre, Apaterno, Amaterno, Numero_contacto_p, Correo_electronico_p) VALUES (?, ?, ?, ?, ?, ?)";

        try {
            con = new Conexion().getConexion();
            ps = con.prepareStatement(sqlPersona);

            // Asignar valores
            ps.setString(1, persona.getIdRut());
            ps.setString(2, persona.getNombre());
            ps.setString(3, persona.getApaterno());
            ps.setString(4, persona.getAmaterno());
            ps.setString(5, persona.getNumeroContactoP());
            ps.setString(6, persona.getCorreoElectronicoP());

            int filasAfectadas = ps.executeUpdate();

            if (filasAfectadas > 0) {
                json.put("mensaje", "Guardado exitosamente");
                return Response.ok(json.toString()).build();
            } else {
                json.put("error", "No se pudo guardar");
                return Response.status(Response.Status.BAD_REQUEST).entity(json.toString()).build();
            }

        } catch (Exception e) {
            json.put("error", e.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(json.toString()).build();
        } finally {
            try { if (ps != null) ps.close(); if (con != null) con.close(); } catch (Exception e) {}
        }
    }
}