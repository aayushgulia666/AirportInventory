package com.aayushgulia.airportinventory.Entities;

import jakarta.persistence.*;

@Entity
public class Aircraft {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(name = "ac_name")
    private String aircraftName;
    @Column(name = "ac_registration")
    private String aircraftRegistration;
    @Column(name = "ac_manufacturer")
    private String aircraftManufacturer;
    @Column(name = "ac_endurance")
    private String aircraftEndurance;
    @Column(name = "ac_wake")
    private String aircraftWake;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAircraftName() {
        return aircraftName;
    }

    public void setAircraftName(String aircraftName) {
        this.aircraftName = aircraftName;
    }

    public String getAircraftRegistration() {
        return aircraftRegistration;
    }

    public void setAircraftRegistration(String aircraftRegistration) {
        this.aircraftRegistration = aircraftRegistration;
    }

    public String getAircraftManufacturer() {
        return aircraftManufacturer;
    }

    public void setAircraftManufacturer(String aircraftManufacturer) {
        this.aircraftManufacturer = aircraftManufacturer;
    }

    public String getAircraftEndurance() {
        return aircraftEndurance;
    }

    public void setAircraftEndurance(String aircraftEndurance) {
        this.aircraftEndurance = aircraftEndurance;
    }

    public String getAircraftWake() {
        return aircraftWake;
    }

    public void setAircraftWake(String aircraftWake) {
        this.aircraftWake = aircraftWake;
    }

    @Override
    public String toString() {
        return "Aircraft{" +
                "id=" + id +
                ", aircraftName='" + aircraftName + '\'' +
                ", aircraftRegistration='" + aircraftRegistration + '\'' +
                ", aircraftManufacturer='" + aircraftManufacturer + '\'' +
                ", aircraftEndurance='" + aircraftEndurance + '\'' +
                ", aircraftWake='" + aircraftWake + '\'' +
                '}';
    }
}
