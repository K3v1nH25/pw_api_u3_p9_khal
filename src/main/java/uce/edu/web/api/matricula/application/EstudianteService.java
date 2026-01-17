package uce.edu.web.api.matricula.application;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.criteria.CriteriaBuilder.In;
import jakarta.transaction.Transactional;
import uce.edu.web.api.matricula.domain.Estudiante;
import uce.edu.web.api.matricula.infraestructure.EstudianteRepository;

@ApplicationScoped
public class EstudianteService {

    @Inject
    private EstudianteRepository estudianteRepository;

    public List<Estudiante> listarTodos() {
        return this.estudianteRepository.listAll();

    }

    public Estudiante consultarPorId(Integer id) {
        return this.estudianteRepository.findById(id.longValue());
    }

    @Transactional
    public void crear(Estudiante estudiante) {
        this.estudianteRepository.persist(estudiante);
    }

    @Transactional
    public void actualizar(Integer id, Estudiante estudiante) {
        Estudiante estu = this.consultarPorId(id);
        estu.setApellido(estudiante.getApellido());
        estu.setNombre(estudiante.getNombre());
        estu.setFechaNacimiento(estudiante.getFechaNacimiento());
        // Se actualiza por el dirty checking
    }

    @Transactional
    public void actualizarParcial(Integer id, Estudiante estudiante) {
        Estudiante estu = this.consultarPorId(id);
        if (estudiante.getNombre() != null) {
            estu.setNombre(estudiante.getNombre());
        }
        if (estudiante.getApellido() != null) {
            estu.setApellido(estudiante.getApellido());
        }
        if (estudiante.getFechaNacimiento() != null) {
            estu.setFechaNacimiento(estudiante.getFechaNacimiento());
        }
        // Se actualiza por el dirty checking

    }

    @Transactional
    public void eliminar(Integer id) {
        this.estudianteRepository.deleteById(id.longValue());
    }

}
