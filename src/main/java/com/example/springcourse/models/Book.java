package com.example.springcourse.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Entity
@Table(name = "Book")
public class Book {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotEmpty(message = "Book name should not be empty!")
    @Pattern(regexp = "[A-Z]\\w*")
    @Column(name = "name")
    private String name;

    @Column(name = "author")
    private String author;

    @Min(value = 700, message = "Year should be greater than 700")
    @Column(name = "year")
    private int year;

    @ManyToOne
    @JoinColumn(name = "reader_id", referencedColumnName = "id")
    private Person person;

    @Column(name = "days_of_use")
    @Temporal(TemporalType.TIMESTAMP)
    private Date daysOfUse;

    @Transient
    private boolean expiration;

    public Book() {}

    public Book(String name, String author, int year) {
        this.name = name;
        this.author = author;
        this.year = year;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public Person getPerson() {
        return person;
    }

    public void setPerson(Person person) {
        this.person = person;
    }

    public Date getDaysOfUse() {
        return daysOfUse;
    }

    public void setDaysOfUse(Date daysOfUse) {
        this.daysOfUse = daysOfUse;
    }

    public boolean isExpiration() {
        return expiration;
    }

    public void setExpiration(boolean expiration) {
        this.expiration = expiration;
    }

    @Override
    public String toString() {
        return name + ", " + author + ", " + year;
    }
}
