package jpa;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@Builder
@EqualsAndHashCode(exclude = "materias")
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "materias")
public class Estudiante {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String apellido;
    private String dni;
    private String email;
    private LocalDate fechaNacimiento;
    private String legajo;
    private String telefono;
    private String direccion;

    @ManyToMany
    @JoinTable(name = "estudiante-materia",
        joinColumns = @JoinColumn(name = "estudiante_id"),
        inverseJoinColumns = @JoinColumn(name = "materia_id"))
    //Lombok con @AllArgsConstructor y/o @Builder, esos constructores pisan tu inicialización por defecto.
    //materias queda en null si no lo pasás explícitamente.
    @Builder.Default
    Set<Materia> materias = new HashSet<>();

    public void addMateria(Materia m){
        materias.add(m);
    }
}
