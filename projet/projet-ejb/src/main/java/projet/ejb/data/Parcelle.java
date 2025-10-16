package projet.ejb.data;

import static javax.persistence.GenerationType.IDENTITY;

import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "parcelle")
public class Parcelle {

    //-------
    // Champs
    //-------
    @Id
    @GeneratedValue(strategy = IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "numero_parcelle", nullable = false, unique = true)
    private int numeroParcelle;

    @Column(name = "surface_m2", nullable = false)
    private double surfaceM2;

    //-------
    // Getters & Setters
    //-------
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getNumeroParcelle() {
        return numeroParcelle;
    }

    public void setNumeroParcelle(int numeroParcelle) {
        this.numeroParcelle = numeroParcelle;
    }

    public double getSurfaceM2() {
        return surfaceM2;
    }

    public void setSurfaceM2(double surfaceM2) {
        this.surfaceM2 = surfaceM2;
    }

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Parcelle other = (Parcelle) obj;
		return id == other.id;
	}

    
    
}
