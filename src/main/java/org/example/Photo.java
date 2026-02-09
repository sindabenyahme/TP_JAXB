package org.example;

import jakarta.xml.bind.annotation.*;

import java.util.Date;


@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "photo")
public class Photo {
    @XmlElement
    private String nom;
    @XmlElement
    private Date date;
    @XmlAttribute
    private int qualite;
    public Photo() {
    }

    public Photo(String nom, Date date, int qualite) {
        this.nom = nom;
        this.date = date;
        this.qualite = qualite;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public int getQualite() {
        return qualite;
    }

    public void setQualite(int qualite) {
        this.qualite = qualite;
    }
}