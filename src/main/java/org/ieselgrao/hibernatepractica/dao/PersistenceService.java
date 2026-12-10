package org.ieselgrao.hibernatepractica.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import javafx.application.Platform;
import org.ieselgrao.hibernatepractica.model.Planet;
import org.ieselgrao.hibernatepractica.model.SolarSystem;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class PersistenceService {

    private static String persistenceUnitName;
    private static EntityManagerFactory emf;

    /*
    * Selecciona la unidad de persistencia creando un EMF;
    *   si ya existe un EMF previo, lo cierra antes de crear uno nuevo;
    */
    public static void selectPersistenceUnit(String puName)
    {
        try
        {
            // Si ya existe un EMF, cerrarlo antes de crear otro
            if (emf != null && emf.isOpen())
            {
                emf.close();
                persistenceUnitName = null;
            }

            emf = Persistence.createEntityManagerFactory(puName);
            persistenceUnitName = puName;
        }
        catch (Exception e)
        {
            String errmensaje = "Error abriendo EMF: " + puName + "\n" + e.getMessage();
            System.out.println(errmensaje);
            throw new RuntimeException(errmensaje, e);
        }
    }

    /*
    * Devuelve el nombre de la unidad de persistencia seleccionada
    */
    public static String getSelectedUnit()
    {
        return persistenceUnitName;
    }

    /*
    * Cierra el EMF
    */
    public static void close() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }

    /*
     * Devuelve un EM nuevo;
     *     cada llamada crea un EM independiente;
     */
    public static EntityManager createEntityManager() {
        if (emf == null || !emf.isOpen()) {
            throw new IllegalStateException("El EntityManagerFactory no está inicializado. Llama antes a selectPersistenceUnit().");
        }
        return emf.createEntityManager();
    }

    /*
    * Ejecutar una sola vez para crear las tablas y insertar datos iniciales;
    * En persistence.xml será necesario descomentar tamporalmente <property name="hibernate.hbm2ddl.auto" value="update" />
    */
    public static void insertHardcodedData()
    {
        EntityManager em = emf.createEntityManager();
        EntityTransaction transaction = em.getTransaction();

        LinkedList<SolarSystem> solarSystems = new LinkedList<>();
        solarSystems.add(new SolarSystem("Sistema Solar", "Sol", 0, 40));
        solarSystems.add(new SolarSystem("Lich System", "Lich", 700, 0.46));
        solarSystems.add(new SolarSystem("Sistema Vulcano", "40 Eridani A", 4.9, 990));
        solarSystems.add(new SolarSystem("Sistema Imdb", "Helion", 42, 2500));

        LinkedList<Planet> solarPlanets = new LinkedList<>();
        solarPlanets.add(new Planet("Mercurio", 0, 3.3011e23, 2439.7, 3.7, LocalDate.of(2023, 1, 15), false));
        solarPlanets.add(new Planet("Venus", 0, 4.8675e24, 6051.8, 8.87, LocalDate.of(2023, 2, 20), false));
        solarPlanets.add(new Planet("Tierra", 1, 5.972e24, 6371.0, 9.80, LocalDate.of(2024, 1, 1), false));
        solarPlanets.add(new Planet("Marte", 2, 6.4171e23, 3389.5, 3.71, LocalDate.of(2023, 5, 5), false));
        solarPlanets.add(new Planet("Júpiter", 95, 1.898e27, 69911.0, 24.79, LocalDate.of(2022, 11, 30), true));
        solarPlanets.add(new Planet("Saturno", 146, 5.683e26, 58232.0, 10.44, LocalDate.of(2023, 10, 10), true));
        solarPlanets.add(new Planet("Urano", 27, 8.681e25, 25362.0, 8.69, LocalDate.of(2023, 9, 25), true));
        solarPlanets.add(new Planet("Neptuno", 16, 1.024e26, 24622.0, 11.15, LocalDate.of(2023, 7, 18), true));
        solarPlanets.add(new Planet("Plutón", 5, 1.309e22, 1188.3, 0.62, LocalDate.of(2023, 4, 12), false));
        solarSystems.get(0).setPlanets(solarPlanets);

        LinkedList<Planet> lichPlanets = new LinkedList<>();
        lichPlanets.add(new Planet("Draugr", 0, 1.194e23, 1400.0, 0.45, LocalDate.of(2012, 1, 21), false));
        lichPlanets.add(new Planet("Poltergeist", 1, 2.568e25, 9400.0, 12.8, LocalDate.of(2013, 1, 21), false));
        lichPlanets.add(new Planet("Phobetor", 2, 2.329e25, 9100.0, 11.2, LocalDate.of(2014, 1, 21), false));
        lichPlanets.add(new Planet("Lich-e", 3, 2.38e21, 450.0, 0.08, LocalDate.of(2002, 2, 10), false));
        solarSystems.get(1).setPlanets(lichPlanets);

        LinkedList<Planet> vulcanPlanets = new LinkedList<>();
        vulcanPlanets.add(new Planet("Vulcan", 1, 0.86e23, 940.0, 0.96, LocalDate.of(2025, 6, 1), false));
        vulcanPlanets.add(new Planet("T'Maris", 0, 0.42e23, 630.0, 0.67, LocalDate.of(2025, 6, 1), false));
        vulcanPlanets.add(new Planet("Sh'velar", 2, 2.3e23, 1350.0, 1.26, LocalDate.of(2025, 6, 1), false));
        vulcanPlanets.add(new Planet("Kolaris", 18, 96.0e23, 9100.0, 1.07, LocalDate.of(2025, 6, 1), true));
        vulcanPlanets.add(new Planet("N'Vareth", 7, 15.4e23, 3800.0, 1.06, LocalDate.of(2025, 6, 1), true));
        solarSystems.get(2).setPlanets(vulcanPlanets);

        LinkedList<Planet> imdbPlanets = new LinkedList<>();
        imdbPlanets.add(new Planet("Tatooine", 0, 3.3011e23, 2439.7, 3.7, LocalDate.of(2023, 1, 15), false));
        imdbPlanets.add(new Planet("Arrakis", 0, 4.8675e24, 6051.8, 8.87, LocalDate.of(2023, 2, 20), false));
        imdbPlanets.add(new Planet("Pandora", 1, 5.972e24, 6371.0, 9.80, LocalDate.of(2024, 1, 1), false));
        imdbPlanets.add(new Planet("Solaris", 2, 6.4171e23, 3389.5, 3.71, LocalDate.of(2023, 5, 5), false));
        solarSystems.get(3).setPlanets(imdbPlanets);

        try
        {
            transaction.begin();
            for (SolarSystem ss : solarSystems)
            {
                em.persist(ss);
            }
            //Confirmamos la transacción
            transaction.commit();
            System.out.println("Todos los datos hardcoded han sido guardados con éxito.");
        }
        catch (Exception e)
        {
            System.out.println("Error guardando datos hardcoded: " + e.getMessage());
            //Deshacemos la transacción
            if (transaction != null && transaction.isActive())
                transaction.rollback();
        }
        finally
        {
            //Cerramos el EM
            if (em.isOpen())
                em.close();
        }

        //Terminamos la aplicación al momento
        System.out.println("Terminamos la ejecución tras hardcoded.");
        Platform.exit();
    }
}

