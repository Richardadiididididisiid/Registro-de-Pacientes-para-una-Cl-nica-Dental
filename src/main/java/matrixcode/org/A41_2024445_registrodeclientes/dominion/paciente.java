package matrixcode.org.A41_2024445_registrodeclientes.dominion;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "pacientes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class paciente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nombre_completo", nullable = false, length = 100)
    private String nombreCompleto;

    @Column(name = "fecha_nacimiento", nullable = false)
    private LocalDate fechaNacimiento;

    @Column(nullable = false, length = 15)
    private String telefono;

    @Column(name = "fecha_registro", updatable = false, insertable = false,
            columnDefinition = "timestamp default current_timestamp")
    private String fechaRegistro;
}

