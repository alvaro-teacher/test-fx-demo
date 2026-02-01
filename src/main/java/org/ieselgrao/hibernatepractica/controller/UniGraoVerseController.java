package org.ieselgrao.hibernatepractica.controller;

import java.io.*;
import java.time.LocalDate;
import java.util.*;

import com.google.gson.Gson;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import org.ieselgrao.hibernatepractica.dao.PersistenceService;
import org.ieselgrao.hibernatepractica.model.Planet;
import org.ieselgrao.hibernatepractica.model.SolarSystem;

/**
 * Controller class for the UniGraoVerse application
 */
public class UniGraoVerseController {

    private List<SolarSystem> solarSystems;

    public UniGraoVerseController() {
        /*PersistenceService.insertHardcodedData();*/
        solarSystems = loadSolarSystems();
    }

    /*
    * Carga todos los SolarSystems (de la unidad de persistencia seleccionada);
    *   no los carga con sus planetas;
    */
    private List<SolarSystem> loadSolarSystems()
    {
        EntityManager em = PersistenceService.createEntityManager(); //Creamos el EM
        List<SolarSystem> solarSystems = null;

        try {
            //Usaremos una consulta de JPQL
            String jpqlQuery = "SELECT p FROM SolarSystem p";
            Query q = em.createQuery(jpqlQuery, SolarSystem.class);
            solarSystems = q.getResultList();
        }
        catch (Exception e) {
            System.out.println("Error al importar todos los sistemas solares: " + e.getMessage());
        }
        finally {
            //Cerramos el EM
            if (em != null && em.isOpen())
                em.close();
        }

        return solarSystems;
    }

    /*
     * Carga un SolarSystem (de la unidad de persistencia seleccionada);
     *   lo carga con sus planetas;
     */
    private SolarSystem loadSolarSystemWithPlanets(int solarSystem_id)
    {
        EntityManager em = PersistenceService.createEntityManager();
        SolarSystem solarSystem = null;

        try {
            //Usaremos una consulta de JPQL
            String jpqlQuery = "SELECT s FROM SolarSystem s LEFT JOIN FETCH s.planets WHERE s.id = :id";
            Query q = em.createQuery(jpqlQuery, SolarSystem.class);
            q.setParameter("id", solarSystem_id);
            solarSystem = (SolarSystem) q.getSingleResult();

        }
        catch (Exception e) {
            System.out.println("Error al importar el sistema solar seleccionado con sus planetas: " + e.getMessage());
        }
        finally {
            //Cerramos el EM
            if (em != null && em.isOpen())
                em.close();
        }

        return solarSystem;
    }

    /**
     * TODO:Add a solar system to the controller. Also, call persistence!
     */
    public void addSolarSystem(String name, String starName, double starDistance, double Radius) {
        // solarSystems.add(new ...)
    }

    /**
     * TODO: Update an existing planet to the controller. Also, call persistence!
     * @return true is succesful, false if fail
     */
    public boolean updatePlanet(int ID, String name, double mass, double Radius, double gravity, LocalDate date) {
        for (SolarSystem solarSystem : solarSystems) {
            for (Planet planet : solarSystem.getPlanets()) {
                if (planet.getId() == ID) {
                    planet.setName(name);
                    planet.setMass(mass);
                    planet.setRadius(Radius);
                    planet.setGravity(gravity);
                    planet.setLastAlbedoMeasurement(date);
                }
            }
        }
        return true;
    }

    /**
     * TODO: You might need to change this code to call persistence. Also, ensure ID is managed somehow!
     */
    public void addPlanet(int solarSystemId, String name, double mass, double radius, double gravity, LocalDate lastAlbedoMeasurement) {
        for (SolarSystem ss : solarSystems)
        {
            if (ss.getId() == solarSystemId)
            {
                ss.getPlanets().add(new Planet(name, mass, radius, gravity, lastAlbedoMeasurement));
                System.out.println("Added new planet to Solar System " + solarSystemId + ". Current size is: " + ss.getPlanets().size());
                return;
            }
        }
        System.err.println("Could not find solar system with id: " + solarSystemId);
    }

    // TODO: remove Planets from Java, but also from persistence
    public void removePlanet(int planetId) {

    }
    public void removeSolarSystem(int solarSystemId){

    }

    /**
     * Get the list of solar systems
     * @return List of solar system in JSON format with keys name, star and radius
     */
    public List<String> getSolarSystemsData()
    {
        List<String> solarSystemsData = new ArrayList<>();
        Gson gson = new Gson();
        for (SolarSystem s : solarSystems){
            Map<String, String> data = new HashMap<>();
            data.put("id", String.valueOf(s.getId()));
            data.put("name", s.getName());
            data.put("star",s.getStarName());
            data.put("distance",String.valueOf(s.getStarDistance()));
            data.put("radius", String.valueOf(s.getRadius()));
            solarSystemsData.add(gson.toJson(data));
        }

        return solarSystemsData;
    }

    /**
     * Get the list of planets for a given solar system
     * @return A list with all planets data, in json format with keys 'name', 'mass' and 'radius'
     */
    public List<String> getPlanetsData(int solarSystemId) {
        List<String> planetsData = new ArrayList<>();
        Gson gson = new Gson();

        // Cargar el SolarSystem seleccionado con sus planets
        SolarSystem ss = loadSolarSystemWithPlanets(solarSystemId);

        for (Planet p : ss.getPlanets()){
            Map<String, String> data = new HashMap<>();
            data.put("id", String.valueOf(p.getId()));
            data.put("name", p.getName());
            data.put("mass", String.valueOf(p.getMass()));
            data.put("radius", String.valueOf(p.getRadius()));
            data.put("gravity", String.valueOf(p.getGravity()));
            data.put("date", String.valueOf(p.getLastAlbedoMeasurement()));
            planetsData.add(gson.toJson(data));
        }

        return planetsData;
    }


}
