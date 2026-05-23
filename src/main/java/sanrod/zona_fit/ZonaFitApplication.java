package sanrod.zona_fit;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import sanrod.zona_fit.modelo.Client;
import sanrod.zona_fit.servicio.ClientServicio;
import sanrod.zona_fit.servicio.IClientServicio;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

@SpringBootApplication
public class ZonaFitApplication implements CommandLineRunner {

	@Autowired
	private IClientServicio clientServicio;
	private static final Logger logger = LoggerFactory.getLogger(ZonaFitApplication.class);
	String newLine = System.lineSeparator();

	public static void main(String[] args) {

		SpringApplication.run(ZonaFitApplication.class, args);
	}


	@Override
	public void run(String... args) throws Exception {
		zonaFitApp();
	}


	private void zonaFitApp(){
		var salir = false;
		var consola = new Scanner(System.in);
		while (!salir){
			var opcion = mostrarMenu(consola);
			salir = ejecutarOpciones(consola, opcion);
			logger.info(newLine);
		}
	}


	private int mostrarMenu(Scanner consola){
		logger.info(""" 
				\n\n*** Aplicación Zona Fit *** 
				1. Listar clientes
				2. Buscar cliente
				3. Agregar cliente
				4. Modificar cliente
				5. Eliminar cliente
				6. Salir
				Elige una opcion: \s
				""");
		return leerEntero(consola);
	}


	private boolean ejecutarOpciones(Scanner consola, Integer opcion) {
		var salir = false;
		switch (opcion){
			case 1 -> listClients();
			case 2 -> findByID(consola);
			case 3 -> addClient(consola);
			case 4 -> updateClient(consola);
			case 5 -> deleteClient(consola);
			case 6 -> {
				logger.info("\n Hasta pronto... \n");
				salir = true;
				consola.close();
			}
			default -> logger.info("Opción NO reconocida... ");
		}
		return salir;
	}


	private void listClients(){
		logger.info( newLine + " --- Lista clientes ---"+ newLine);
		clientServicio.listClients().forEach(cliente -> logger.info("{}", cliente + "\n"));
	}


	private void findByID(Scanner consola){
		logger.info( newLine + " ---  Buscar cliente por id ---"+ newLine);
		var idCliente = leerEntero(consola);
		clientServicio.clientByID(idCliente).ifPresentOrElse(
				client ->{
					logger.info("cliente encontrado: \t {}", client);
				},
				()->{
					logger.info("Cliente con id {} no encontrado", idCliente);
				}
		);
	}


	private void addClient(Scanner consola){
		logger.info( newLine + " ---  Añadir cliente nuevo ---"+ newLine);
		logger.info("Introduce nombre de cliente: \t");
		var nameClient = consola.nextLine();
		logger.info("Introduce apellido del cliente: \t");
		var lastnameClient = consola.nextLine();
		logger.info("Introduce identificador de cliente: \t");
		var membershipClient = leerEntero(consola);
		var newClient = new Client();
		newClient.setName(nameClient);
		newClient.setLastName(lastnameClient);
		newClient.setMembership(membershipClient);
		clientServicio.saveClient(newClient);
	}


	private void updateClient(Scanner consola){
		logger.info( newLine + " ---  Modificar datos cliente ---"+ newLine);
		logger.info("Introduce id del cliente a modificar: \t ");
		var updateID = leerEntero(consola);
		clientServicio.clientByID(updateID).ifPresentOrElse(
				client ->{
					logger.info("Introducir nombre: \t");
					var updateName = consola.nextLine();
					logger.info("Introduce apellido: \t");
					var updateLastName = consola.nextLine();
					logger.info("Introduce numero de cliente: \t");
					var updateMembership = leerEntero(consola);
					client.setName(updateName);
					client.setLastName(updateLastName);
					client.setMembership(updateMembership);
					clientServicio.saveClient(client);
					logger.info("Datos modificados correctament");
				},
				()->{
					logger.info("Cliente no encontrado con el id " + updateID);
				}
		);
	}


	private void deleteClient(Scanner consola){
		logger.info( newLine + " ---  Eliminar cliente ---"+ newLine);
		logger.info("Introduce el id del cliente a eliminar: \t");
		var deleteID = leerEntero(consola);
		clientServicio.clientByID(deleteID).ifPresentOrElse(
				client -> {
					clientServicio.deletClient(client);
					logger.info("Cliente con id {} eliminado", deleteID);
				},
				()->{
					logger.warn("Cliente no encontrado con el id " + deleteID);
				}
		);
	}


	private Integer leerEntero(Scanner consola){
		while(true){
			try{
				return Integer.parseInt(consola.nextLine());
			} catch(NumberFormatException e){
				logger.error("Tienes que introducir un número: \t");
			}
		}
	}
}