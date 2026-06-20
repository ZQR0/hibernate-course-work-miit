package com.yaroslav.course.entity;

import jakarta.persistence.*;
import org.hibernate.Hibernate;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = "rents")
public class RentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "housing_id")
    private HousingEntity housing;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "guest_id", nullable = false)
    private GuestEntity guest;

    @Column(name = "price", nullable = false, columnDefinition = "numeric(10,2)")
    private BigDecimal price;

    @Column(name = "rent_date", nullable = false)
    private LocalDate rentDate;

    @Column(name = "leaving_date")
    private LocalDate leavingDate;

    @Column(name = "payed", nullable = false)
    private Boolean payed;

    public RentEntity(Integer id, HousingEntity housing, GuestEntity guest, BigDecimal price, LocalDate rentDate, LocalDate leavingDate, Boolean payed) {
        setId(id);
        setHousing(housing);
        setGuest(guest);
        setPrice(price);
        setRentDate(rentDate);
        setLeavingDate(leavingDate);
        setPayed(payed);
    }

    public RentEntity(HousingEntity housing, GuestEntity guest, BigDecimal price, LocalDate rentDate, LocalDate leavingDate, Boolean payed) {
        setHousing(housing);
        setGuest(guest);
        setPrice(price);
        setRentDate(rentDate);
        setLeavingDate(leavingDate);
        setPayed(payed);
    }

    public RentEntity() {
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

    public GuestEntity getGuest() {
        return guest;
    }

    public void setGuest(GuestEntity guest) {
        this.guest = guest;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public LocalDate getRentDate() {
        return rentDate;
    }

    public void setRentDate(LocalDate rentDate) {
        this.rentDate = rentDate;
    }

    public LocalDate getLeavingDate() {
        return leavingDate;
    }

    public void setLeavingDate(LocalDate leavingDate) {
        this.leavingDate = leavingDate;
    }

    public Boolean getPayed() {
        return payed;
    }

    public void setPayed(Boolean payed) {
        this.payed = payed;
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) return true;
        if (o == null || Hibernate.getClass(o) != Hibernate.getClass(this)) return false;
        RentEntity that = (RentEntity) o;
        return Objects.equals(getId(), that.getId()) && Objects.equals(getHousing(), that.getHousing()) && Objects.equals(getGuest(), that.getGuest());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getHousing(), getGuest());
    }
}
