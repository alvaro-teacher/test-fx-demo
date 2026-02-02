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

    /*//Esta lista solo tiene los sistemas solares, pero no sus planetas
    //  Nunca debemos acceder a getPlanets() desde los objetos guardados en solarSystems
    private List<SolarSystem> solarSystems;*/

    private SolarSystemDAO ssdao = new SolarSystemDAO();
    private PlanetDAO pdao = new PlanetDAO();

    /*
     * Add a solar system to the controller. Also, call persistence!
     */
    public void addSolarSystem(String name, String starName, double starDistance, double radius)
    {
        SolarSystem ss = new SolarSystem(name, starName, starDistance, radius);
        ssdao.save(ss); // Persistir
        System.out.println("Añadido un nuevo sistema solar: " + name);
    }

    /*
     * Update an existing planet to the controller. Also, call persistence!
     *     return true is succesful, false if fail
     */
    public boolean updatePlanet(int planetId, String name, double mass, double radius, double gravity, LocalDate date)
    {
        Planet planet = pdao.find(planetId);
        if (planet == null) {
            System.out.println("No se encontró planeta con id: " + planetId);
            return false;
        }

        // Actualizar objeto
        planet.setName(name);
        planet.setMass(mass);
        planet.setRadius(radius);
        planet.setGravity(gravity);
        planet.setLastAlbedoMeasurement(date);

        // Persistir
        pdao.update(planet);

        return true;
    }

    /*
     * Add a planet to persistence
     */
    public void addPlanet(int solarSystemId, String name, double mass, double radius, double gravity, LocalDate lastAlbedoMeasurement)
    {
        // Cargar el sistema solar con sus planetas
        SolarSystem ss = ssdao.findWithPlanets(solarSystemId);
        if (ss == null) {
            System.out.println("No se pudo encontrar sistema solar con id: " + solarSystemId);
            return;
        }

        // Crear el nuevo planeta y añadirlo al objeto del sistema solar
        Planet planet = new Planet(name, mass, radius, gravity, lastAlbedoMeasurement);
        planet.setSolarSystem(ss);
        ss.getPlanets().add(planet);

        // Persistir
        ssdao.update(ss);
        System.out.println("Añadido nuevo planeta al sistema solar " + solarSystemId);
    }

    /*
    * Remove Planet from persistence
    */
    public void removePlanet(int planetId)
    {
        pdao.delete(planetId); // Persistir
        System.out.println("Planeta eliminado: " + planetId);
    }

    /*
    * Remove SolarSystem from Java, but also from persistence
    */
    public void removeSolarSystem(int solarSystemId)
    {
        SolarSystem ss = ssdao.find(solarSystemId);

        if (ss != null) {
            ssdao.delete(solarSystemId);
            System.out.println("Sistema solar eliminado: " + solarSystemId);
        }
        else {
            System.out.println("Sistema solar no encontrado: " + solarSystemId);
        }
    }

    /*
     * Get the list of solar systems
     *   return List of solar system in JSON format with keys name, star and radius
     */
    public List<String> getSolarSystemsData()
    {
        List<SolarSystem> systems = ssdao.findAll();
        List<String> solarSystemsData = new ArrayList<>();
        Gson gson = new Gson();

        for (SolarSystem s : systems)         {
            Map<String, String> data = new HashMap<>();
            data.put("id", String.valueOf(s.getId()));
            data.put("name", s.getName());
            data.put("star", s.getStarName());
            data.put("distance", String.valueOf(s.getStarDistance()));
            data.put("radius", String.valueOf(s.getRadius()));
            solarSystemsData.add(gson.toJson(data));
        }

        return solarSystemsData;
    }

    /**
     * Get the list of planets for a given solar system
     *   return a list with all planets data, in json format with keys 'name', 'mass' and 'radius'
     */
    public List<String> getPlanetsData(int solarSystemId)
    {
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
