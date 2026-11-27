package in.coderarmy;

import in.coderarmy.entities.Employee;
import in.coderarmy.persistence.CustomPersistenceUnitInfo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import org.hibernate.jpa.HibernatePersistenceProvider;

import java.util.HashMap;
import java.util.Map;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
	public static void main(String[] args) {
		String puName = "pu-name";
		Map<String, String> props = new HashMap<>();

		EntityManagerFactory emf =  new HibernatePersistenceProvider()
				.createContainerEntityManagerFactory(new CustomPersistenceUnitInfo(puName), props);
		EntityManager em = emf.createEntityManager(); // represents the context

		try {
			em.getTransaction().begin();

		//	Employee e1 = em.find(Employee.class, 1); // is from the context
		//	e1.setName("John Doe");
		// em.find() -- finds by primary key get from DB and add to the context
		//	em.remove(e1); // Remove instance from the context marking for removal
			// em.detach() // taking the entity out of the context
			// em.refresh() // Mirros the context from the database
			// em.merge() // merges the entity from outside the context to the context

			Employee e2 = new Employee();
			e2.setId(1);
			e2.setName("Mary");
			e2.setAddress("Bangalore");
			em.persist(e2);
		//	em.persist(e2); -- adding an entity in the context

		//	System.out.println(e1);
		// em.merge() --
			// em.refresh()
			em.getTransaction().commit();
		} finally {
			em.close();
		}
	}
}