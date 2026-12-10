package org.ieselgrao.hibernatepractica.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Query;
import org.ieselgrao.hibernatepractica.model.Planet;
import org.ieselgrao.hibernatepractica.model.SolarSystem;

import java.util.List;

public class PlanetDAO {

    /*
    * Carga y devuelve un Planet, buscando por id;
    *   En su referencia a su solarSystem, cargará el solarSystem sin sus planetas;
    */
    public Planet find(int id)
    {
        //Creamos el EM
        EntityManager em = PersistenceService.createEntityManager();

        Planet planet = null;

        try {
            planet = em.find(Planet.class, id);

        }
        catch (Exception e) {
            String errmensaje = "Error al importar planeta con id: " + id + ". Message: " + e.getMessage();
            System.out.println(errmensaje);
            throw new RuntimeException(errmensaje, e);
        }
        finally {
            //Cerramos el EM
            if (em != null && em.isOpen())
                em.close();
        }

        return planet;
    }

    public void save(Planet planet)
    {
        //Creamos el EM
        EntityManager em = PersistenceService.createEntityManager();
        EntityTransaction transaction = em.getTransaction();

        try {
            transaction.begin(); //Iniciamos la transacción
            em.persist(planet);
            transaction.commit(); //Confirmamos la transacción

            System.out.println("Guardado con éxito planeta con id: " + planet.getId());
        }
        catch (Exception e) {
            //Deshacemos la transacción
            if (transaction != null && transaction.isActive())
                transaction.rollback();

            String errmensaje = "Error al persistir planeta con id: " + planet.getId() + ". Message: " + e.getMessage();
            System.out.println(errmensaje);
            throw new RuntimeException(errmensaje, e);
        }
        finally {
            //Cerramos el EM
            if (em.isOpen())
                em.close();
        }
    }

    public void update(Planet planet)
    {
        EntityManager em = PersistenceService.createEntityManager();
        EntityTransaction transaction = em.getTransaction();

        try {
            transaction.begin();
            // em.merge(planet); // ops lo comenté
            transaction.commit();
            System.out.println("Actualizado con éxito planeta con id: " + planet.getId());
        }
        catch (Exception e) {
            if (transaction != null && transaction.isActive())
                transaction.rollback();

            String errmensaje = "Error al persistir planeta con id: " + planet.getId() + ". Message: " + e.getMessage();
            System.out.println(errmensaje);
            throw new RuntimeException(errmensaje, e);
        }
        finally {
            if (em.isOpen())
                em.close();
        }
    }

    /*
    * Elimina un Planet, seleccionado por id
    *   También ajusta el SolarSystem al que pertenecía para mantener su coherencia
    */
    public void delete(int id)
    {
        EntityManager em = PersistenceService.createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        Planet planet = null;

        try {
            transaction.begin();

            //Ligamos el EM al objeto que queremos eliminar (cargando con este mismo EM el objeto)
            planet = em.find(Planet.class, id);
            //Eliminamos de la persistencia el registro del objeto planet
            //  Como la referencia @OneToMany del objeto padre a los objetos hijos tiene orphanRemoval=true,
            //  no lo haremos eliminando directamente el hijo (em.remove(planet);), sino eliminando su referencia en la List del padre;
            if (planet != null)
            {
                //Eliminamos la referencia al planet en la lista del solarSystem
                SolarSystem ss = new SolarSystemDAO().findWithPlanets(planet.getSolarSystem().getId());  //No sirve SolarSystem ss = planet.getSolarSystem(); porque este solarSystem no tiene sus planetas
                ss.getPlanets().remove(planet);

                //Eliminamos la referencia al solarSystem en el planet
                planet.setSolarSystem(null);
            }

            transaction.commit();
            System.out.println("Eliminado con éxito planeta con id: " + id);
        }
        catch (Exception e) {
            if (transaction != null && transaction.isActive())
                transaction.rollback();

            String errmensaje = "Error al eliminar planeta con id: " + id + ". Message: " + e.getMessage();
            System.out.println(errmensaje);
            throw new RuntimeException(errmensaje, e);
        }
        finally {
            if (em.isOpen())
                em.close();
        }
    }
}

