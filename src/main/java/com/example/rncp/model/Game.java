package com.example.rncp.model;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "games")
public class Game {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    private Date releaseDate;

    private String developer;

    private String editor;

    private String cover; //url piece, need some work in service to work

    private Float average_rating;

    //GETTERS SETTERS


}
