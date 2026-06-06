package sn.lindor.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Type")
public class Type {

    @Id
    @Column(name = "code", length = 5, nullable = false)
    private String code;

    @Column(name = "nom", length = 200, nullable = false)
    private String nom;

    public Type() {
    }

    public Type(String code, String nom) {
        this.code = code;
        this.nom = nom;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }
}
