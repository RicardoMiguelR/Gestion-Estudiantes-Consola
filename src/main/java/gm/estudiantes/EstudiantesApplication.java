package gm.estudiantes;

import gm.estudiantes.model.Estudiante;
import gm.estudiantes.service.EstudianteService;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class EstudiantesApplication implements CommandLineRunner {

	@Autowired
	private EstudianteService estudianteService;

	private static final Logger logger = LoggerFactory.getLogger(EstudiantesApplication.class);

	String nl = System.lineSeparator();

	public static void main(String[] args) {

		logger.info("Ejecutando aplicación");
		SpringApplication.run(EstudiantesApplication.class, args);
		logger.info("Finalizando aplicación");

	}

	@Override
	public void run(String... args) throws Exception {
		logger.info("Ejecutando el metodo run");
		var salir = false;
		var consola = new Scanner(System.in);
		while (!salir) {
			mostrarMenu();
			salir = ejecutarOpciones(consola);
			logger.info(nl);
		}
	}

	private void mostrarMenu() {
		logger.info(nl);
		logger.info("""
				°°° Gestión de estudiantes °°°
				1. Listar estudiantes
				2. Buscar estudiante
				3. Agregar estudiante
				4. Modificar estudiante
				5. Eliminar estudiante
				6. Salir
				Elige una opción: """);
	}

	private boolean ejecutarOpciones(Scanner consola) {
		var opcion= Integer.parseInt(consola.nextLine());
		var salir = false;
		switch (opcion) {
			case 1 -> {
				logger.info(nl + "Listado de estudiantes" + nl);
				List<Estudiante> estudiantes = estudianteService.listarEstudiantes();
				estudiantes.forEach((estudiante -> logger.info(estudiante.toString() + nl)));
			}

			case 2 -> {
				logger.info("Introduce el ID de estudiante a buscar: ");
				var idEstudiante = Integer.parseInt(consola.nextLine());
				Estudiante estudiante = estudianteService.buscarEstudiantePorId(idEstudiante);
				if (estudiante != null) {
					logger.info("Estudiante encontrado: " + estudiante + nl);
				} else {
					logger.info("Estudiante no encontrado con el id: " + idEstudiante + nl);
				}
			}

			case 3 -> {
				logger.info("Agregar un estudiante: " + nl);
				logger.info("Nombre: ");
				var nombre = consola.nextLine();
				logger.info("Apellido: ");
				var apellido = consola.nextLine();
				logger.info("Telefono: ");
				var telefono = consola.nextLine();
				logger.info("Email: ");
				var email = consola.nextLine();

				var estudiante = new Estudiante();
				estudiante.setNombre(nombre);
				estudiante.setApellido(apellido);
				estudiante.setTelefono(telefono);
				estudiante.setEmail(email);

				estudianteService.guardarEstudiante(estudiante);

				logger.info("El estudiante " + estudiante + " ha sido agregado" + nl);
			}

			case 4 -> {
				logger.info("Modificar estudiante: " + nl);
				logger.info("Id del estudiante: ");
				var idEstudiante = Integer.parseInt(consola.nextLine());

				Estudiante estudiante = estudianteService.buscarEstudiantePorId(idEstudiante);

				if (estudiante != null) {
					logger.info("Nombre: ");
					var nombre = consola.nextLine();
					logger.info("Apellido: ");
					var apellido = consola.nextLine();
					logger.info("Telefono: ");
					var telefono = consola.nextLine();
					logger.info("Email: ");
					var email = consola.nextLine();

					estudiante.setNombre(nombre);
					estudiante.setApellido(apellido);
					estudiante.setTelefono(telefono);
					estudiante.setEmail(email);

					estudianteService.guardarEstudiante(estudiante);
					logger.info("Estudiante " + estudiante + " modificado");
				} else {
					logger.info("Estudiante con el id " + idEstudiante + " no encontrado");
				}
			}

			case 5 -> {
				logger.info("Elimina un estudiante: " + nl);
				logger.info("Id del estudiante: ");
				var idEstudiante = Integer.parseInt(consola.nextLine());

				Estudiante estudiante = estudianteService.buscarEstudiantePorId(idEstudiante);

				if (estudiante != null) {
					estudianteService.eliminarEstudiante(estudiante);
					logger.info("Estudiante " + estudiante + " eliminado" + nl);
				} else {
					logger.info("Estudiante con el id " + idEstudiante + " no encontrado" + nl);
				}
			}

			case 6 -> {
				logger.info("¡Hasta pronto!" + nl + nl);
				consola.close();
				salir = true;
			}

			default -> {
				logger.info("Opcion inválida" + opcion + nl);
			}
		}
		return salir;
	}
}
