package matrixcode.org.A41_2024445_registrodeclientes.dominion;

import matrix
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PacienteService {

    private final PacienteRepository repository;

    public PacienteService(PacienteRepository repository) {
        this.repository = repository;
    }

    public Paciente registrar(Paciente paciente) {
        return repository.save(paciente);
    }

    public List<Paciente> listarTodos() {
        return repository.findAll();
    }

    public Optional<Paciente> buscarPorId(Integer id) {
        return repository.findById(id);
    }

    public Paciente actualizar(Paciente paciente) {
        return repository.save(paciente);
    }

    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}