package com.yaroslav.course.entity;

import jakarta.persistence.*;
import org.hibernate.Hibernate;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Entity
@Table(name = "guests")
public class GuestEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "last_name", length = 50, nullable = false)
    private String lastName;

    @Column(name = "first_name", length = 50, nullable = false)
    private String firstName;

    @Column(name = "patronymic", length = 50)
    private String patronymic;

    @Column(name = "passport_series", unique = true, length = 4, nullable = false)
    private String passportSeries;

    @Column(name = "passport_number", unique = true, length = 6, nullable = false)
    private String passportNumber;

    @Column(name = "balance", nullable = false, columnDefinition = "numeric(10,2)")
    private BigDecimal balance;

    @OneToMany(mappedBy = "guest", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private Set<RentEntity> rents;

    public GuestEntity(Integer id, String lastName, String firstName, String patronymic, String passportSeries, String passportNumber, BigDecimal balance) {
        setId(id);
        setLastName(lastName);
        setFirstName(firstName);
        setPatronymic(patronymic);
        setPassportSeries(passportSeries);
        setPassportNumber(passportNumber);
        setBalance(balance);
        this.rents = new HashSet<>();
    }

    public GuestEntity(String lastName, String firstName, String patronymic, String passportSeries, String passportNumber, BigDecimal balance) {
        setLastName(lastName);
        setFirstName(firstName);
        setPatronymic(patronymic);
        setPassportSeries(passportSeries);
        setPassportNumber(passportNumber);
        setBalance(balance);
        this.rents = new HashSet<>();
    }

    public GuestEntity() {
        this.rents = new HashSet<>();
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getPatronymic() {
        return patronymic;
    }

    public void setPatronymic(String patronymic) {
        this.patronymic = patronymic;
    }

    public String getPassportSeries() {
        return passportSeries;
    }

    public void setPassportSeries(String passportSeries) {
        this.passportSeries = passportSeries;
    }

    public String getPassportNumber() {
        return passportNumber;
    }

    public void setPassportNumber(String passportNumber) {
        this.passportNumber = passportNumber;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public Set<RentEntity> getRents() {
        return rents;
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
        if (rent.getGuest() != this) {
            rent.setGuest(this);
        }
    }

    public void removeRent(RentEntity rent) {
        if (this.rents == null || rent == null) {
            return;
        }
        if (this.rents.remove(rent)) {
            rent.setGuest(null);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) return true;
        if (o == null || Hibernate.getClass(o) != Hibernate.getClass(this)) return false;
        GuestEntity that = (GuestEntity) o;
        return Objects.equals(getId(), that.getId()) && Objects.equals(getPassportSeries(), that.getPassportSeries()) && Objects.equals(getPassportNumber(), that.getPassportNumber());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getPassportSeries(), getPassportNumber());
    }
}
