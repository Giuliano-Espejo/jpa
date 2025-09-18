package jpa;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        // Crear la fábrica de EntityManager (se crea una sola vez en toda la app)
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("miUnidad");
        EntityManager em = emf.createEntityManager();

        try {
            // ============================
            // CREATE - Insertar datos
            // ============================
            em.getTransaction().begin(); // inicia la transacción
            Materia m1 = new Materia.MateriaBuilder().
                    nombre("programacion 3").
                    cargaHoraria(8).
                    profesor("Giuliano Espejo").
                    descripcion("Programacion 3 dicta java con spring y HTML, CSS, JS, TS").build();

            Materia m2 = new Materia.MateriaBuilder().
                    nombre("programacion 2").
                    cargaHoraria(4).
                    profesor("Ariel Enferrel").
                    descripcion("Programacion 2 dicta java ").build();
            Materia m3 = new Materia.MateriaBuilder().
                    nombre("metodologia").
                    cargaHoraria(4).
                    profesor("Marcos ").
                    descripcion("Metodologia dicta testing").build();


            Estudiante e1 = new Estudiante.EstudianteBuilder().
                    nombre("Alumno").
                    apellido("1").
                    dni("12346578").
                    email("test@gmail.com").
                    fechaNacimiento(LocalDate.of(2004, 2, 29)).
                    legajo("50607").
                    telefono("2612515732").
                    direccion("direccion1").build();


            Estudiante e2 = new Estudiante.EstudianteBuilder().
                    nombre("Alumno").
                    apellido("2").
                    dni("12346578").
                    email("test@gmail.com").
                    fechaNacimiento(LocalDate.of(2004, 2, 29)).
                    legajo("50607").
                    telefono("2612515732").
                    direccion("direccion1").build();

            Estudiante e3 = new Estudiante.EstudianteBuilder().
                    nombre("Alumno").
                    apellido("3").
                    dni("12346578").
                    email("test@gmail.com").
                    fechaNacimiento(LocalDate.of(2004, 2, 29)).
                    legajo("50607").
                    telefono("2612515732").
                    direccion("direccion1").build();


            Curso c1 = new Curso.CursoBuilder().
                    nombre("LIE").
                    descripcion("Laboratorio  de Ingenieria Electronica").
                    anio(2).
                    turno("tarde").
                    cupoMaximo(48).build();
            Curso c2 = new Curso.CursoBuilder().
                    nombre("LIBM").
                    descripcion("Laboratorio  IBM").
                    anio(2).
                    turno("tarde").
                    cupoMaximo(40).build();
            Curso c3 = new Curso.CursoBuilder().
                    nombre("Aula 4").
                    descripcion("Aula Basica Cuerpo principal").
                    anio(2).
                    turno("tarde").
                    cupoMaximo(50).build();

            // ==================
            // RELACIONES
            //===================

            // estudiante -> materia
            e1.addMateria(m1);
            e1.addMateria(m3);
            e2.addMateria(m2);
            e2.addMateria(m3);
            e3.addMateria(m2);
            e3.addMateria(m1);

            //Curso -> estudiante

            c1.addEstudiante(e1);
            c1.addEstudiante(e3);
            c2.addEstudiante(e2);
            c2.addEstudiante(e3);
            c3.addEstudiante(e1);
            c3.addEstudiante(e2);

            //PERSISTENCIA

            em.persist(m1);
            em.persist(m2);
            em.persist(m3);
            em.persist(e1);
            em.persist(e2);
            em.persist(e3);
            em.persist(c1);
            em.persist(c2);
            em.persist(c3);
            em.getTransaction().commit(); // confirma cambios

            // ============================
            // READ - Obtener datos
            // ============================
            System.out.println("\n ENTIDADES GUARDADAS \n");
            System.out.println("\n📌 Lista de Materias en BD:");
            List<Materia> materias = em.createQuery("SELECT m FROM Materia m", Materia.class).getResultList();
            materias.forEach(System.out::println);



            System.out.println("\n📌 Lista de Estudiantes en BD:");
            List<Estudiante> estudiantes = em.createQuery("SELECT e FROM Estudiante e", Estudiante.class).getResultList();
            estudiantes.forEach(System.out::println);



            System.out.println("\n📌 Lista de Cursos en BD:");
            List<Curso> cursos = em.createQuery("SELECT c FROM Curso c", Curso.class).getResultList();
            cursos.forEach(System.out::println);

            System.out.println("\n\n");

            System.out.println("4.	Recuperar el curso y mostrar la lista de estudiantes en consola.");
            Curso curso = em.createQuery("SELECT c FROM Curso c WHERE c.id = 1", Curso.class).getSingleResult();
            System.out.println("Curso recuperado -> id = 1");
            System.out.println(curso);
            System.out.println("Estudiantes: ");
            curso.getEstudiantes().forEach(System.out::println);
            System.out.println("\n ==================================\n");
            System.out.println("5.	Recuperar 2 Estudiantes y mostrar sus materia.");
            System.out.println("Estudiantes recuperados id 1 y 2");
            Estudiante er1 = em.createQuery("SELECT e FROM Estudiante e WHERE e.id = 1", Estudiante.class).getSingleResult();
            Estudiante er2 = em.createQuery("SELECT e FROM Estudiante e WHERE e.id = 2", Estudiante.class).getSingleResult();
            System.out.println("Estudiante 1");
            System.out.println(er1);
            System.out.println("Materias:");
            er1.getMaterias().forEach(System.out::println);
            System.out.println("\n\n");
            System.out.println("Estudiante 2");
            System.out.println(er2);
            System.out.println("Materias:");
            er2.getMaterias().forEach(System.out::println);


        } catch (Exception e) {
            // rollback si algo falla en la transacción activa
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();  // libera la conexión
            emf.close(); // cierra el pool
        }

    }
}
