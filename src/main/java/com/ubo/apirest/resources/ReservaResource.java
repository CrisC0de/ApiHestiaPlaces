package com.ubo.apirest.resources;

import com.ubo.apirest.db.Conexion;
import com.ubo.apirest.model.Reserva;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.json.JSONObject;
import java.sql.Connection;
import java.sql.PreparedStatement;

@Path("/reservas")
public class ReservaResource {

    @POST
    @Path("/eliminar") 
    @Consumes(MediaType.APPLICATION_JSON) 
    @Produces(MediaType.APPLICATION_JSON) 
    public Response eliminarReserva(Reserva reserva) {
        Connection con = null;
        PreparedStatement ps = null;
        JSONObject json = new JSONObject();


        String sql = "DELETE FROM reserva WHERE id_reserva = ?";

        try {
            con = new Conexion().getConexion();
            ps = con.prepareStatement(sql);
            

            ps.setInt(1, reserva.getIdReserva());

            int filasAfectadas = ps.executeUpdate();

            if (filasAfectadas > 0) {
                json.put("mensaje", "Reserva eliminada exitosamente");
                json.put("idEliminado", reserva.getIdReserva());
                return Response.ok(json.toString()).build();
            } else {
                json.put("mensaje", "No se encontró ninguna reserva con ese ID");
                return Response.status(Response.Status.NOT_FOUND).entity(json.toString()).build();
            }

        } catch (Exception e) {
            e.printStackTrace();
            json.put("error", "Error al eliminar reserva: " + e.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(json.toString()).build();
        } finally {
            try { if (ps != null) ps.close(); if (con != null) con.close(); } catch (Exception ex) {}
        }
    }
}