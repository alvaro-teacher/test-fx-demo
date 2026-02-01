package org.ieselgrao.hibernatepractica.controller;

import java.io.*;
import java.time.LocalDate;
import java.util.*;

import com.google.gson.Gson;
import org.ieselgrao.hibernatepractica.dao.PlanetDAO;
import org.ieselgrao.hibernatepractica.dao.SolarSystemDAO;
import org.ieselgrao.hibernatepractica.model.Planet;
import org.ieselgrao.hibernatepractica.model.SolarSystem;

/**
 * Controller class for the UniGraoVerse application
 */
public class UniGraoVerseController {

    //Esta lista solo tiene los sistemas solares, pero no sus planetas
    //  Nunca debemos acceder a getPlanets() desde los objetos guardados en solarSystems
    private List<SolarSystem> solarSystems;

    private SolarSystemDAO ssdao = new SolarSystemDAO();
    private PlanetDAO pdao = new PlanetDAO();

    public UniGraoVerseController()
    {
        solarSystems = loadSolarSystems();
    }

    /*
    * Carga todos los SolarSystems; no los carga con sus planetas;
    */
    private List<SolarSystem> loadSolarSystems()
    {
        return ssdao.findAll();
    }

    /*
     * Add a solar system to the controller. Also, call persistence!
     */
    public void addSolarSystem(String name, String starName, double starDistance, double radius)
    {
        SolarSystem ss = new SolarSystem(name, starName, starDistance, radius);

        // Persistencia
        ssdao.save(ss);

        // Coherencia en memoria
        solarSystems.add(ss);

        System.out.println("Añadido un nuevo sistema solar: " + name);
    }

    /*
     * Update an existing planet to the controller. Also, call persistence!
     *     return true is succesful, false if fail
     */
    public boolean updatePlanet(int planetId, String name, double mass, double radius, double gravity, LocalDate date)
    {
        // Cargar el planeta directamente desde la BD
        Planet planet = pdao.find(planetId);
        if (planet == null) {
            System.out.println("No se encontró planeta con id: " + planetId);
            return false;
        }

        // Actualizar en memoria
        planet.setName(name);
        planet.setMass(mass);
        planet.setRadius(radius);
        planet.setGravity(gravity);
        planet.setLastAlbedoMeasurement(date);

        // Persistencia
        pdao.update(planet);

        return true;
    }


    /*
     * Add a planet to the controller. Also, call persistence!
     */
    public void addPlanet(int solarSystemId, String name, double mass, double radius, double gravity, LocalDate lastAlbedoMeasurement) {

        // Cargar el sistema solar con sus planetas
        SolarSystem ss = ssdao.findWithPlanets(solarSystemId);
        if (ss == null) {
            System.out.println("No se pudo encontrar sistema solar con id: " + solarSystemId);
            return;
        }

        Planet planet = new Planet(name, mass, radius, gravity, lastAlbedoMeasurement);

        // Coherencia en memoria
        ss.getPlanets().add(planet);
        planet.setSolarSystem(ss);

        // Persistencia
        ssdao.update(ss);

        System.out.println("Añadido nuevo planeta al sistema solar " + solarSystemId);
    }

    /*
    * Remove Planet from Java, but also from persistence
    */
    public void removePlanet(int planetId)
    {
        // Cargar el planeta directamente desde la BD
        Planet planet = pdao.find(planetId);
        if (planet == null) {
            System.out.println("Planeta no encontrado: " + planetId);
            return;
        }

        // Cargar el sistema solar con sus planetas
        SolarSystem ss = ssdao.findWithPlanets(planet.getSolarSystem().getId()); //SolarSystem ss = planet.getSolarSystem();

        // Coherencia en memoria
        ss.getPlanets().remove(planet);
        planet.setSolarSystem(null);

        // Persistencia
        pdao.delete(planetId); //En su lugar también podría actualizar desde el padre con: ssdao.update(ss);

        System.out.println("Planeta eliminado: " + planetId);
    }

    /*
    * Remove SolarSystem from Java, but also from persistence
    */
    public void removeSolarSystem(int solarSystemId)
    {
        SolarSystem toRemove = null;

        for (SolarSystem ss : solarSystems)
        {
            if (ss.getId() == solarSystemId)
            {
                toRemove = ss;
                break;
            }
        }

        if (toRemove != null)
        {
            // Coherencia en memoria
            solarSystems.remove(toRemove);

            // Persistencia
            ssdao.delete(solarSystemId);

            System.out.println("Sistema solar eliminado: " + solarSystemId);
        }
        else
        {
            System.err.println("Sistema solar no encontrado: " + solarSystemId);
        }
    }

    /*
     * Get the list of solar systems
     *     return List of solar system in JSON format with keys name, star and radius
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
     *   return a list with all planets data, in json format with keys 'name', 'mass' and 'radius'
     */
    public List<String> getPlanetsData(int solarSystemId) {
        List<String> planetsData = new ArrayList<>();
        Gson gson = new Gson();

        // Cargar el SolarSystem seleccionado con sus planets
        SolarSystem ss = ssdao.findWithPlanets(solarSystemId);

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
