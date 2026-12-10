package org.ieselgrao.hibernatepractica.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Query;
import org.ieselgrao.hibernatepractica.model.Planet;
import org.ieselgrao.hibernatepractica.model.SolarSystem;

import java.util.List;

public class SolarSystemDAO {

    /*
     * Carga y devuelve un SolarSystem, buscando por id
     */
    public SolarSystem find(int id)
    {
        //Creamos el EM
        EntityManager em = PersistenceService.createEntityManager();

        SolarSystem ss = null;

        try {
            ss = em.find(SolarSystem.class, id);
        }
        catch (Exception e) {
            String errmensaje = "Error al importar sistema solar con id: " + id + ". Message: " + e.getMessage();
            System.out.println(errmensaje);
            throw new RuntimeException(errmensaje, e);
        }
        finally {
            //Cerramos el EM
            if (em != null && em.isOpen())
                em.close();
        }

        return ss;
    }


    public SolarSystem findWithPlanets(int id)
    {
        //Creamos el EM
        EntityManager em = PersistenceService.createEntityManager();

        SolarSystem ss = null;

        try {
            ss = em.find(SolarSystem.class, id);

            // Fuerza la carga de la lista (la cual no se cargaría por tener fetch = FetchType.LAZY)
            ss.getPlanets().size();
        }
        catch (Exception e) {
            String errmensaje = "Error al importar sistema solar con id: " + id + ". Message: " + e.getMessage();
            System.out.println(errmensaje);
            throw new RuntimeException(errmensaje, e);
        }
        finally {
            //Cerramos el EM
            if (em != null && em.isOpen())
                em.close();
        }

        return ss;
    }

    /*
     * Carga todos los SolarSystems (de la unidad de persistencia seleccionada);
     *   no los carga con sus planetas;
     */
    public List<SolarSystem> findAll()
    {
        EntityManager em = PersistenceService.createEntityManager(); //Creamos el EM
        List<SolarSystem> solarSystems = null;

        try {
            //Usaremos una consulta de JPQL
            String jpqlQuery = "SELECT s FROM SolarSystem s";
            Query q = em.createQuery(jpqlQuery, SolarSystem.class);
            solarSystems = q.getResultList();
        }
        catch (Exception e) {
            String errmensaje = "Error al importar todos los sistemas solares: " + e.getMessage();
            System.out.println(errmensaje);
            throw new RuntimeException(errmensaje, e);
        }
        finally {
            //Cerramos el EM
            if (em != null && em.isOpen())
                em.close();
        }

        return solarSystems;
    }

    public void save(SolarSystem ss)
    {
        //Creamos el EM
        EntityManager em = PersistenceService.createEntityManager();
        EntityTransaction transaction = em.getTransaction();

        try {
            transaction.begin(); //Iniciamos la transacción
            em.persist(ss);
            transaction.commit(); //Confirmamos la transacción

            System.out.println("Guardado con éxito sistema solar con id: " + ss.getId());
        }
        catch (Exception e) {
            //Deshacemos la transacción
            if (transaction != null && transaction.isActive())
                transaction.rollback();

            String errmensaje = "Error al persistir sistema solar con id: " + ss.getId() + ". Message: " + e.getMessage();
            System.out.println(errmensaje);
            throw new RuntimeException(errmensaje, e);
        }
        finally {
            //Cerramos el EM
            if (em.isOpen())
                em.close();
        }
    }

    public void update(SolarSystem ss)
    {
        //Creamos el EM
        EntityManager em = PersistenceService.createEntityManager();
        EntityTransaction transaction = em.getTransaction();

        try {
            transaction.begin();
            em.merge(ss);
            transaction.commit();
            System.out.println("Actualizado con éxito sistema solar con id: " + ss.getId());
        }
        catch (Exception e) {
            if (transaction != null && transaction.isActive())
                transaction.rollback();

            String errmensaje = "Error al persistir sistema solar con id: " + ss.getId() + ". Message: " + e.getMessage();
            System.out.println(errmensaje);
            throw new RuntimeException(errmensaje, e);
        }
        finally {
            if (em.isOpen())
                em.close();
        }
    }

    /*
     * Elimina un SolarSystem, seleccionado por id
     *   También se eliminan sus Planet hijos.
     */
    public void delete(int id)
    {
        EntityManager em = PersistenceService.createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        SolarSystem ss = null;

        try {
            transaction.begin();

            //Ligamos el EM al objeto que queremos eliminar (cargando con este mismo EM el objeto)
            ss = em.find(SolarSystem.class, id);
            //Eliminamos de la persistencia el registro del objeto ss
            //  Como la referencia @OneToMany del objeto padre a los objetos hijos tiene CascadeType.ALL, también se eliminarán automáticamente los registros de los objetos hijos;
            if (ss != null)
                em.remove(ss);

            transaction.commit();
            System.out.println("Eliminado con éxito sistema solar con id: " + id);
        }
        catch (Exception e) {
            if (transaction != null && transaction.isActive())
                transaction.rollback();

            String errmensaje = "Error al eliminar sistema solar con id: " + id + ". Message: " + e.getMessage();
            System.out.println(errmensaje);
            throw new RuntimeException(errmensaje, e);
        }
        finally {
            if (em.isOpen())
                em.close();
        }
    }

}
