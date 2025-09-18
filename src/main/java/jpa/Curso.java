package jpa;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Builder
@EqualsAndHashCode(exclude = "estudiantes")
@Setter
@Getter
@ToString(exclude = "estudiantes")
@NoArgsConstructor
@AllArgsConstructor
public class Curso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String descripcion;
    private int anio;
    private String turno;
    private int cupoMaximo;

    @OneToMany
    @JoinColumn(name = "curso_id")
    //Lombok con @AllArgsConstructor y/o @Builder, esos constructores pisan tu inicialización por defecto.
    //estudiantes queda en null si no lo pasás explícitamente.
    @Builder.Default
    private Set<Estudiante> estudiantes = new HashSet<>();

    public void addEstudiante(Estudiante e){
        estudiantes.add(e);
    }
}
