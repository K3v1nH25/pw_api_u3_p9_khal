package uce.edu.web.api.matricula.application;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.web.api.matricula.domain.Materia;
import uce.edu.web.api.matricula.infraestructure.MateriaRepository;

@ApplicationScoped
public class MateriaService {

    @Inject
    private MateriaRepository materiaRepository;

    public List<Materia> listarTodos() {
        return this.materiaRepository.listAll();

    }

    public Materia consultarPorId(Integer id) {
        return this.materiaRepository.findById(id.longValue());
    }

    @Transactional
    public void crear(Materia materia) {
        this.materiaRepository.persist(materia);
    }

    @Transactional
    public void actualizar(Integer id, Materia materia) {
        Materia mat = this.consultarPorId(id);
        mat.setNombre(materia.getNombre());
        mat.setCodigo(materia.getCodigo());
        mat.setCreditos(materia.getCreditos());
        mat.setDescripcion(materia.getDescripcion());
        // Se actualiza por el dirty checking
    }

    @Transactional
    public void actualizarParcial(Integer id, Materia materia) {
        Materia mat = this.consultarPorId(id);
        if (materia.getNombre() != null) {
            mat.setNombre(materia.getNombre());
        }
        if (materia.getCodigo() != null) {
            mat.setCodigo(materia.getCodigo());
        }
        if (materia.getCreditos() != null) {
            mat.setCreditos(materia.getCreditos());
        }
        if (materia.getDescripcion() != null) {
            mat.setDescripcion(materia.getDescripcion());
        }
        // Se actualiza por el dirty checking

    }

    @Transactional
    public void eliminar(Integer id) {
        this.materiaRepository.deleteById(id.longValue());
    }

}
