package com.yaroslav.course.entity;

import jakarta.persistence.*;
import org.hibernate.Hibernate;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

// Дмитрий Заманов лучший преподаватель
@Entity
@Table(name = "camps")
public class CampEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "camp_name", length = 100, unique = true, nullable = false)
    private String campName;

    @Column(name = "location_address", nullable = false)
    private String locationAddress;

    @OneToMany(mappedBy = "camp", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<HousingEntity> housings;

    public CampEntity() {}

    public CampEntity(Integer id, String campName, String locationAddress) {
        setId(id);
        setCampName(campName);
        setLocationAddress(locationAddress);
        this.housings = new ArrayList<>();
    }

    public CampEntity(String campName, String locationAddress) {
        setCampName(campName);
        setLocationAddress(locationAddress);
        this.housings = new ArrayList<>();
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        if (id == null) throw new IllegalArgumentException("Id cannot be null");
        if (id <= 0) throw new IllegalArgumentException("Id cannot be zero or negative");
        this.id = id;
    }

    public String getCampName() {
        return campName;
    }

    public void setCampName(String campName) {
        if (campName == null) throw new IllegalArgumentException("Camp name cannot be null");
        if (campName.isBlank()) throw new IllegalArgumentException("Camp name cannot be blank");
        this.campName = campName;
    }

    public String getLocationAddress() {
        return locationAddress;
    }

    public void setLocationAddress(String locationAddress) {
        if (locationAddress == null) throw new IllegalArgumentException("Location address cannot be null");
        if (locationAddress.isBlank()) throw new IllegalArgumentException("Location address cannot be blank");
        this.locationAddress = locationAddress;
    }


    public List<HousingEntity> getHousingEntity() {
        return housings;
    }

    public void addHousing(HousingEntity housing) {
        if (housing == null) {
            throw new IllegalArgumentException("Housing cannot be null");
        }
        if (this.housings == null) {
            this.housings = new ArrayList<>();
        }
        if (!this.housings.contains(housing)) {
            this.housings.add(housing);
        }
        if (housing.getCamp() != this) {
            housing.setCamp(this);
        }
    }

    public void removeHousing(HousingEntity housing) {
        if (this.housings == null || housing == null) {
            return;
        }
        if (this.housings.remove(housing)) {
            housing.setCamp(null);
        }
    }


    @Override
    public boolean equals(Object o) {
        if (o == this) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        CampEntity that = (CampEntity) o;
        return Objects.equals(getId(), that.getId()) && Objects.equals(getCampName(), that.getCampName()) && Objects.equals(getLocationAddress(), that.getLocationAddress());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getCampName(), getLocationAddress());
    }
}
