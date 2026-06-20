package com.yaroslav.course.entity;

import jakarta.persistence.*;
import org.hibernate.Hibernate;

import java.util.Objects;

@Entity
@Table(name = "inventory")
public class InventoryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "housing_id")
    private HousingEntity housing;

    @Column(name = "sleeping_bags", nullable = false, columnDefinition = "smallint")
    private Short sleepingBags;

    @Column(name = "bikes", nullable = false, columnDefinition = "smallint")
    private Short bikes;

    @Column(name = "bed_linen", nullable = false, columnDefinition = "smallint")
    private Short bedLinen;

    public InventoryEntity(Integer id, HousingEntity housing, Short sleepingBags, Short bikes, Short bedLinen) {
        setId(id);
        setHousing(housing);
        setSleepingBags(sleepingBags);
        setBikes(bikes);
        setBedLinen(bedLinen);
    }

    public InventoryEntity(HousingEntity housing, Short sleepingBags, Short bikes, Short bedLinen) {
        setHousing(housing);
        setSleepingBags(sleepingBags);
        setBikes(bikes);
        setBedLinen(bedLinen);
    }

    public InventoryEntity() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public HousingEntity getHousing() {
        return housing;
    }

    public void setHousing(HousingEntity housing) {
        this.housing = housing;
    }

    public Short getSleepingBags() {
        return sleepingBags;
    }

    public void setSleepingBags(Short sleepingBags) {
        this.sleepingBags = sleepingBags;
    }

    public Short getBikes() {
        return bikes;
    }

    public void setBikes(Short bikes) {
        this.bikes = bikes;
    }

    public Short getBedLinen() {
        return bedLinen;
    }

    public void setBedLinen(Short bedLinen) {
        this.bedLinen = bedLinen;
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        InventoryEntity that = (InventoryEntity) o;
        return Objects.equals(getId(), that.getId()) && Objects.equals(getHousing(), that.getHousing());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getHousing());
    }
}

