package com.yaroslav.course.entity;

import jakarta.persistence.*;
import org.hibernate.Hibernate;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Entity
@Table(name = "housing")
public class HousingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "camp_id", nullable = false)
    private CampEntity camp;

    @Column(name = "comfort_level", nullable = false)
    private Short comfortLevel;

    @Column(name = "price", nullable = false)
    private BigDecimal price;

    @Column(name = "housing_type", length = 50, nullable = false)
    private String housingType;

    @Column(name = "condition")
    private String condition;

    @Column(name = "busyness", nullable = false)
    private Boolean busyness;

    @OneToMany(mappedBy = "housing", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private Set<InventoryEntity> inventories;

    @OneToMany(mappedBy = "housing", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private Set<ServiceEntity> services;

    @OneToMany(mappedBy = "housing", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private Set<RentEntity> rents;

    public HousingEntity(Integer id, CampEntity camp, Short comfortLevel, BigDecimal price, String housingType, String condition, Boolean busyness) {
        setId(id);
        setCamp(camp);
        setComfortLevel(comfortLevel);
        setPrice(price);
        setHousingType(housingType);
        setCondition(condition);
        setBusyness(busyness);
        this.inventories = new HashSet<>();
        this.services = new HashSet<>();
        this.rents = new HashSet<>();
    }

    public HousingEntity(CampEntity camp, Short comfortLevel, BigDecimal price, String housingType, String condition, Boolean busyness) {
        setCamp(camp);
        setComfortLevel(comfortLevel);
        setPrice(price);
        setHousingType(housingType);
        setCondition(condition);
        setBusyness(busyness);
        this.inventories = new HashSet<>();
        this.services = new HashSet<>();
    }


    public HousingEntity() {
        this.inventories = new HashSet<>();
        this.services = new HashSet<>();
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public CampEntity getCamp() {
        return camp;
    }

    public void setCamp(CampEntity camp) {
        this.camp = camp;
    }

    public Short getComfortLevel() {
        return comfortLevel;
    }

    public void setComfortLevel(Short comfortLevel) {
        this.comfortLevel = comfortLevel;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getHousingType() {
        return housingType;
    }

    public void setHousingType(String housingType) {
        this.housingType = housingType;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public Boolean getBusyness() {
        return busyness;
    }

    public void setBusyness(Boolean busyness) {
        this.busyness = busyness;
    }

    public Set<InventoryEntity> getInventories() {
        return inventories;
    }

    public Set<ServiceEntity> getServices() {
        return services;
    }

    public Set<RentEntity> getRents() {
        if (this.rents == null) {
            this.rents = new HashSet<>();
        }
        return rents;
    }

    public void addInventory(InventoryEntity inventory) {
        if (inventory == null) {
            throw new IllegalArgumentException("Inventory cannot be null");
        }
        if (this.inventories == null) {
            this.inventories = new HashSet<>();
        }
        if (!this.inventories.contains(inventory)) {
            this.inventories.add(inventory);
        }
        if (inventory.getHousing() != this) {
            inventory.setHousing(this);
        }
    }

    public void removeInventory(InventoryEntity inventory) {
        if (this.inventories == null || inventory == null) {
            return;
        }
        if (this.inventories.remove(inventory)) {
            inventory.setHousing(null);
        }
    }

    public void addService(ServiceEntity service) {
        if (service == null) {
            throw new IllegalArgumentException("Service cannot be null");
        }
        if (this.services == null) {
            this.services = new HashSet<>();
        }
        if (!this.services.contains(service)) {
            this.services.add(service);
        }
        if (service.getHousing() != this) {
            service.setHousing(this);
        }
    }

    public void removeService(ServiceEntity service) {
        if (this.services == null || service == null) {
            return;
        }
        if (this.services.remove(service)) {
            service.setHousing(null);
        }
    }

    public void addRent(RentEntity rent) {
        if (rent == null) {
            throw new IllegalArgumentException("Rent cannot be null");
        }
        if (this.rents == null) {
            this.rents = new HashSet<>();
        }
        if (!this.rents.contains(rent)) {
            this.rents.add(rent);
        }
        if (rent.getHousing() != this) {
            rent.setHousing(this);
        }
    }

    public void removeRent(RentEntity rent) {
        if (this.rents == null || rent == null) {
            return;
        }
        if (this.rents.remove(rent)) {
            rent.setHousing(null);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        HousingEntity that = (HousingEntity) o;
        return Objects.equals(getId(), that.getId()) && Objects.equals(getCamp(), that.getCamp());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getCamp());
    }
}
