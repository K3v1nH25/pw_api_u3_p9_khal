package uce.edu.web.api.matricula.application;

import java.util.ArrayList;
import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.web.api.matricula.application.representation.EstudianteRepresentation;
import uce.edu.web.api.matricula.domain.Estudiante;
import uce.edu.web.api.matricula.infraestructure.EstudianteRepository;

@ApplicationScoped
public class EstudianteService {

    @Inject
    private EstudianteRepository estudianteRepository;

    public List<EstudianteRepresentation> listarTodos() {
        List<EstudianteRepresentation> list = new ArrayList<>();
        for (Estudiante estudiante : this.estudianteRepository.listAll()) {
            list.add(this.mapperToEr(estudiante));
        }
        return list;
    }

    public EstudianteRepresentation consultarPorId(Integer id) {
        return this.mapperToEr(this.estudianteRepository.findById(id.longValue()));
    }

    @Transactional
    public void crear(EstudianteRepresentation estudiante) {
        this.estudianteRepository.persist(this.mapperToEstudiante(estudiante));
    }

    @Transactional
    public void actualizar(Integer id, EstudianteRepresentation estudiante) {
        Estudiante estu = this.estudianteRepository.findById(id.longValue());
        estu.setApellido(estudiante.apellido);
        estu.setNombre(estudiante.nombre);
        estu.setFechaNacimiento(estudiante.fechaNacimiento);
        // Se actualiza por el dirty checking
    }

    @Transactional
    public void actualizarParcial(Integer id, EstudianteRepresentation estudiante) {
        Estudiante estu = this.estudianteRepository.findById(id.longValue());
        if (estudiante.nombre != null) {
            estu.setNombre(estudiante.nombre);
        }
        if (estudiante.apellido != null) {
            estu.setApellido(estudiante.apellido);
        }
        if (estudiante.fechaNacimiento != null) {
            estu.setFechaNacimiento(estudiante.fechaNacimiento);
        }
        // Se actualiza por el dirty checking

    }

    @Transactional
    public void eliminar(Integer id) {
        this.estudianteRepository.deleteById(id.longValue());
    }

    public List<Estudiante> buscarPorProvincia(String provincia) {
        return this.estudianteRepository.find("provincia", provincia).list();
        // return this.estudianteRepository.find("provincia = ?1 and genero = ?2",
        // provincia, genero).list();
    }

    public List<Estudiante> buscarPorProvinciaGenero(String provincia, String genero) {
        // return this.estudianteRepository.find("provincia", provincia).list();
        return this.estudianteRepository.find("provincia = ?1 and genero = ?2", provincia, genero).list();
    }

    private EstudianteRepresentation mapperToEr(Estudiante est) {
        EstudianteRepresentation estRep = new EstudianteRepresentation();
        estRep.id = est.getId();
        estRep.nombre = est.getNombre();
        estRep.apellido = est.getApellido();
        estRep.fechaNacimiento = est.getFechaNacimiento();
        estRep.provincia = est.getProvincia();
        estRep.genero = est.getGenero();
        return estRep;
    }

    private Estudiante mapperToEstudiante(EstudianteRepresentation est) {
        Estudiante estU = new Estudiante();
        estU.setNombre(est.nombre);
        estU.setApellido(est.apellido);
        estU.setFechaNacimiento(est.fechaNacimiento);
        estU.setGenero(est.genero);
        estU.setProvincia(est.provincia);
        return estU;
    }

}
