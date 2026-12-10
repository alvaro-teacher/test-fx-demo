package org.ieselgrao.hibernatepractica.model;

import jakarta.persistence.*;

import java.util.LinkedList;
import java.util.List;

@Entity
public class SolarSystem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //Para que Hibernate lo autogenere (autoincremental)
    private int id;
    @Column(name="name")
    private String name;
    @Column(name="star_name")
    private String starName;
    @Column(name="star_distance")
    private double starDistance; // Main star distance to the Sun, in parsecs
    @Column(name="radius")
    private double Radius;      // Distance to most far away planet, in UA

    @OneToMany(mappedBy = "solarSystem", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Planet> planets;
    // 'mappedBy' indica que la FK en Planet está en su atributo solarSystem
    // 'cascade = ALL' hace que al persistir un SolarSystem se persistan también sus Planet
    // por defecto tiene 'fetch = FetchType.LAZY', lo cual hace que no se carguen los planetas al cargar el solarSystem, salvo que acceda a ellos antes de cerrar el EM


    //Contructor sin parámetros requerido por Hibernate
    public SolarSystem()
    {
    }

    public SolarSystem(String name, String starName, double starDistance, double Radius) {
        this.name = name;
        this.starName = starName;
        this.starDistance = starDistance;
        this.Radius = Radius;
        this.planets = new LinkedList<>();
    }

    // Setters and getters
    public int getId(){
        return id;
    }
    public void setId(int id){  // Should be removed in the future, since ID should not be assigned this way
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new UniverseException(UniverseException.INVALID_NAME);
        }
        this.name = name;
    }

    public String getStarName() {
        return starName;
    }

    public void setStarName(String starName) {
        if (name == null || name.trim().isEmpty()) {
            throw new UniverseException(UniverseException.INVALID_NAME);
        }
        this.starName = starName;
    }

    public double getStarDistance() {
        return starDistance;
    }

    public void setStarDistance(double starDistance) {
        if (starDistance < 0) {
            throw new UniverseException(UniverseException.INVALID_DISTANCE);
        }
        this.starDistance = starDistance;
    }

    public double getRadius() {
        return Radius;
    }

    public void setRadius(double Radius) {
        // Perhaps we could add a minimum solar system radius
        this.Radius = Radius;
    }

    public List<Planet> getPlanets() {
        return planets;
    }
    public void setPlanets(List<Planet> planets) {
        if (planets == null || planets.isEmpty())
        {
            throw new UniverseException(UniverseException.INVALID_PLANET_LIST);
        }
        for (Planet p : planets)
        {
            p.setSolarSystem(this);  // Asignamos a cada planeta, este sistema solar
        }
        this.planets = planets; // Asignamos a este sistema solar, la lista de planetas pasada
    }



}