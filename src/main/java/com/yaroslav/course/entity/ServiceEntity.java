package com.yaroslav.course.entity;

import jakarta.persistence.*;
import org.hibernate.Hibernate;

import java.math.BigDecimal;
import java.util.Objects;

@Entity
@Table(name = "service")
public class ServiceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "housing_id", nullable = false)
    private HousingEntity housing;

    @Column(name = "price", nullable = false)
    private BigDecimal price;

    @Column(name = "type", length = 100)
    private String type;

    public ServiceEntity(Integer id, HousingEntity housing, BigDecimal price, String type) {
        setId(id);
        setHousing(housing);
        setPrice(price);
        setType(type);
    }

    public ServiceEntity(HousingEntity housing, BigDecimal price, String type) {
        setHousing(housing);
        setPrice(price);
        setType(type);
    }

    public ServiceEntity() {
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

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) return true;
        if (o == null || Hibernate.getClass(o) != Hibernate.getClass(this)) return false;
        ServiceEntity that = (ServiceEntity) o;
        return Objects.equals(getId(), that.getId()) && Objects.equals(getHousing(), that.getHousing());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getHousing());
    }
}
