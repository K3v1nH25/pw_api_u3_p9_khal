package uce.edu.web.api.matricula.interfaces;

import java.util.List;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import uce.edu.web.api.matricula.application.EstudianteService;
import uce.edu.web.api.matricula.application.HijoService;
import uce.edu.web.api.matricula.application.representation.EstudianteRepresentation;
import uce.edu.web.api.matricula.application.representation.HijoRepresentation;
import uce.edu.web.api.matricula.application.representation.LinkDTO;
import uce.edu.web.api.matricula.domain.Estudiante;

@Path("/estudiantes")
@Consumes("application/json")
@Produces("application/json")
public class EstudianteResource {

    @Inject
    private EstudianteService estudianteService;

    @Inject
    private HijoService hijoService;

    @Context
    private UriInfo info;

    @GET
    @Path("")
    @RolesAllowed("admin")
    // @PermitAll
    // esta produciendo, por eso esta mostrando
    @Produces(MediaType.APPLICATION_JSON)
    public List<EstudianteRepresentation> encontrarTodos() {
        return this.construirLinks(this.estudianteService.listarTodos());
    }

    @GET
    @Path("/{id}")
    // @PermitAll
    @RolesAllowed("admin")
    @Produces(MediaType.APPLICATION_JSON)
    public EstudianteRepresentation consultarPoId(@PathParam("id") Integer idTest) {
        return this.construirLinks(this.estudianteService.consultarPorId(idTest));
    }

    @POST
    @Path("")
    @RolesAllowed("admin")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response guardar(EstudianteRepresentation estudiante) {
        this.estudianteService.crear(estudiante);
        return Response.status(Response.Status.CREATED).entity(estudiante).build();
    }

    @PUT
    @Path("/{id}")
    @RolesAllowed("admin")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response actualizar(@PathParam("id") Integer id, EstudianteRepresentation estudiante) {
        this.estudianteService.actualizar(id, estudiante);
        return Response.status(209).entity(estudiante).build();
    }

    @PATCH
    @Path("/{id}")
    @RolesAllowed("admin")
    @Consumes(MediaType.APPLICATION_JSON)
    public void actualizarParcial(@PathParam("id") Integer id, EstudianteRepresentation estudiante) {
        this.estudianteService.actualizarParcial(id, estudiante);
    }

    @DELETE
    @Path("/{id}")
    @RolesAllowed("admin")
    public void borrar(@PathParam("id") Integer id) {
        this.estudianteService.eliminar(id);
    }

    @GET
    @Path("/provincia")
    @RolesAllowed("admin")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Estudiante> buscarPorProvincia(@QueryParam("provincia") String provincia) {
        return this.estudianteService.buscarPorProvincia(provincia);
    }

    @GET
    @Path("/provincia/genero")
    @RolesAllowed("admin")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Estudiante> buscarPorProvinciaGenero(@QueryParam("provincia") String provincia,
            @QueryParam("genero") String genero) {
        return this.estudianteService.buscarPorProvinciaGenero(provincia, genero);
    }

    @GET
    @Path("/{id}/hijos")
    @RolesAllowed("admin")
    @Produces(MediaType.APPLICATION_JSON)
    public List<HijoRepresentation> buscarPorIdDelEstudiante(@PathParam("id") Integer id) {
        return this.hijoService.buscarPorIdDelEstudiante(id);
    }


    private EstudianteRepresentation construirLinks(EstudianteRepresentation er) {
        String self = this.info.getBaseUriBuilder().path(EstudianteResource.class).path(String.valueOf(er.getId()))
                .build().toString();

        String hijos = this.info.getBaseUriBuilder().path(EstudianteResource.class).path(String.valueOf(er.getId()))
                .path("hijos").build().toString();

        er.setLinks(List.of(new LinkDTO(self, "self"), new LinkDTO(hijos, "hijos")));
        return er;
    }

    private List<EstudianteRepresentation> construirLinks(List<EstudianteRepresentation> estudiantes) {
        for (EstudianteRepresentation er : estudiantes) {
            String self = this.info.getBaseUriBuilder()
                    .path(EstudianteResource.class)
                    .path(String.valueOf(er.getId()))
                    .build()
                    .toString();

            String hijos = this.info.getBaseUriBuilder()
                    .path(EstudianteResource.class)
                    .path(String.valueOf(er.getId()))
                    .path("hijos")
                    .build()
                    .toString();

            er.setLinks(List.of(new LinkDTO(self, "self"), new LinkDTO(hijos, "hijos")));
        }
        return estudiantes;
    }
}
