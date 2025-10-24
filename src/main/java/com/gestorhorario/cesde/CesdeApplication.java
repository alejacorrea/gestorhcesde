package com.gestorhorario.cesde;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;

import com.gestorhorario.cesde.model.Aula;
import com.gestorhorario.cesde.model.HorarioAdministrador;
import com.gestorhorario.cesde.model.HorarioProfesor;
import com.gestorhorario.cesde.model.Materia;
import com.gestorhorario.cesde.model.Persona;
import com.gestorhorario.cesde.model.Sede;
import com.gestorhorario.cesde.model.TipoPersona;
import com.gestorhorario.cesde.repository.AulaRepository;
import com.gestorhorario.cesde.repository.HorarioAdministradorRepository;
import com.gestorhorario.cesde.repository.HorarioProfesorRepository;
import com.gestorhorario.cesde.repository.MateriaRepository;
import com.gestorhorario.cesde.repository.PersonaRepository;
import com.gestorhorario.cesde.repository.SedeRepository;
import com.gestorhorario.cesde.repository.TipoPersonaRepository;

@SpringBootApplication
public class CesdeApplication implements CommandLineRunner {

	@Autowired
	private TipoPersonaRepository tipoPersonaRepository;

	@Autowired
	private PersonaRepository personaRepository;

	@Autowired
	private MateriaRepository materiaRepository;

	@Autowired
	private SedeRepository sedeRepository;

	@Autowired
	private AulaRepository aulaRepository;

	@Autowired
	private HorarioAdministradorRepository horarioAdministradorRepository;

	@Autowired
	private HorarioProfesorRepository horarioProfesorRepository;

	public static void main(String[] args) {
		SpringApplication.run(CesdeApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println("x---\n--- CRUD BÁSICO ---");

		// // CREATE TipoPersona
		// System.out.println("x---\n1. Rol Administrador...");
		// TipoPersona persona = new TipoPersona("Profesor");
		// tipoPersonaRepository.save(persona);
		// System.out.println("Rol guardado: " + persona);

		// // READ
		// System.out.println("x---\n2. Leyendo todos los roles...");
		// tipoPersonaRepository.findAll().forEach(System.out::println);

		// // CREATE Persona
		// System.out.println("x---\n1. Rol Administrador...");
		// TipoPersona profesorRol = tipoPersonaRepository.findById(2L)
		// .orElseThrow(() -> new RuntimeException("Rol no encontrado"));
		// Persona profesor = new Persona("102401231", "Juan Perez", "profesor",
		// "password123", profesorRol);
		// personaRepository.save(profesor);
		// System.out.println("Rol guardado: " + profesor);

		// // READ
		// System.out.println("x---\n2. Leyendo todos los roles...");
		// personaRepository.findAll().forEach(System.out::println);

		// // CREATE Materia
		// System.out.println("x---\n1. Creando materia...");
		// Materia materia = new Materia("Logica de Programacion");
		// materiaRepository.save(materia);
		// System.out.println("Materia guardada: " + materia);

		// // READ
		// System.out.println("x---\n2. Leyendo todas las materias...");
		// materiaRepository.findAll().forEach(System.out::println);

		// // CREATE Sede
		// System.out.println("x---\n1. Creando sede...");
		// Sede sede = new Sede("Bello");
		// sedeRepository.save(sede);
		// System.out.println("Sede guardada: " + sede);

		// // READ
		// System.out.println("x---\n2. Leyendo todas las sedes...");
		// sedeRepository.findAll().forEach(System.out::println);

		// // CREATE Aula
		// System.out.println("x---\n1. Creando sede...");
		// Sede sede = new Sede("Bello");
		// sedeRepository.save(sede);
		// System.out.println("Sede guardada: " + sede);

		// // READ
		// System.out.println("x---\n2. Leyendo todas las sedes...");
		// sedeRepository.findAll().forEach(System.out::println);

		// // CREATE Aula
		// System.out.println("x---\n1. Creando aula...");
		// Sede sedeExistente = sedeRepository.findById(1L)
		// 		.orElseThrow(() -> new RuntimeException("Sede no encontrada"));

		// Aula aula102 = new Aula("102", 25L, sedeExistente);
		// aulaRepository.save(aula102);
		// System.out.println("Aula guardada: " + aula102);

		// // READ
		// System.out.println("x---\n2. Leyendo todas las aulas...");
		// aulaRepository.findAll().forEach(System.out::println);

	// 	 // CREATE HorarioAdministrador
    // System.out.println("\nx--x---\nCreando Horario Administrador...");
    
    
    // Materia materia = materiaRepository.findById(1L)
    //     .orElseThrow(() -> new RuntimeException("Materia no encontrada"));
    
    // Sede sede = sedeRepository.findById(1L)
    //     .orElseThrow(() -> new RuntimeException("Sede no encontrada"));
    
    // Aula aula = aulaRepository.findById(1L)
    //     .orElseThrow(() -> new RuntimeException("Aula no encontrada"));
    
    // Persona profesor = personaRepository.findById("102401231")
    //     .orElseThrow(() -> new RuntimeException("Persona no encontrada"));
    
    // HorarioAdministrador horario = new HorarioAdministrador(
    //     LocalDate.of(2025, 06, 23),  
    //     LocalDate.of(2025, 11, 15),  
    //     LocalTime.of(14, 15),          
    //     LocalTime.of(17, 15),         
    //     LocalDate.of(2025, 06, 23),   
    //     LocalDate.of(2025, 11, 15),  
    //     "Jueves",                     
    //     materia,
    //     sede,
    //     aula,
    //     profesor
    // );
    
    // horarioAdministradorRepository.save(horario);
    // System.out.println("Horario Administrador guardado: " + horario);
    
    // // READ 
    // System.out.println("\nx--x---\nLeyendo todos los horarios...");
    // horarioAdministradorRepository.findAll().forEach(System.out::println);

	// // CREATE HorarioProfesor
    // System.out.println("\nx--x---\nCreando Horario Profesor...");
    
    
    // Persona profesor = personaRepository.findById("102401231")
    //     .orElseThrow(() -> new RuntimeException("Profesor no encontrado"));
    
    
    // HorarioProfesor horarioProf = new HorarioProfesor(
    //     "Matematicas",                    
    //     LocalDate.of(2025, 06, 23),     
    //     LocalTime.of(8, 0),              
    //     LocalTime.of(10, 0),            
    //     "UdeA",                         
    //     "Lunes",                         
    //     LocalDate.of(2025, 11, 14),    
    //     profesor                         
    // );
    
    // horarioProfesorRepository.save(horarioProf);
    // System.out.println("Horario Profesor guardado: " + horarioProf);
    
    // // READ 
    // System.out.println("\nx--x---\nLeyendo todos los horarios de profesores...");
    // horarioProfesorRepository.findAll().forEach(System.out::println);

	}
}