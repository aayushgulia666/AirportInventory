package com.aayushgulia.airportinventory.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Aerodrome {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String aerodromeName;
    private String aerodromeIATA;
    private String aerodromeElevation;
    private int runwayAvailable;
    private String aerodromeType;
    private boolean isControlled;
    private boolean isNavAidAvailable;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAerodromeName() {
        return aerodromeName;
    }

    public void setAerodromeName(String aerodromeName) {
        this.aerodromeName = aerodromeName;
    }

    public String getAerodromeIATA() {
        return aerodromeIATA;
    }

    public void setAerodromeIATA(String aerodromeIATA) {
        this.aerodromeIATA = aerodromeIATA;
    }

    public String getAerodromeElevation() {
        return aerodromeElevation;
    }

    public void setAerodromeElevation(String aerodromeElevation) {
        this.aerodromeElevation = aerodromeElevation;
    }

    public int getRunwayAvailable() {
        return runwayAvailable;
    }

    public void setRunwayAvailable(int runwayAvailable) {
        this.runwayAvailable = runwayAvailable;
    }

    public String getAerodromeType() {
        return aerodromeType;
    }

    public void setAerodromeType(String aerodromeType) {
        this.aerodromeType = aerodromeType;
    }

    public boolean isControlled() {
        return isControlled;
    }

    public void setControlled(boolean controlled) {
        isControlled = controlled;
    }

    public boolean isNavAidAvailable() {
        return isNavAidAvailable;
    }

    public void setNavAidAvailable(boolean navAidAvailable) {
        isNavAidAvailable = navAidAvailable;
    }

    @Override
    public String toString() {
        return "Airport{" +
                "id=" + id +
                ", aerodromeName='" + aerodromeName + '\'' +
                ", aerodromeIATA='" + aerodromeIATA + '\'' +
                ", aerodromeElevation='" + aerodromeElevation + '\'' +
                ", runwayAvailable=" + runwayAvailable +
                ", aerodromeType='" + aerodromeType + '\'' +
                ", isControlled=" + isControlled +
                ", isNavAidAvailable=" + isNavAidAvailable +
                '}';
    }
}
