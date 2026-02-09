
package mypackage;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour nuageType complex type.
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.
 * 
 * <pre>
 * &lt;complexType name="nuageType"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="nom" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="especes" type="{}especesType"/&gt;
 *         &lt;element name="altitude" type="{}altitudeType"/&gt;
 *       &lt;/sequence&gt;
 *       &lt;attribute name="hydrometeore" type="{http://www.w3.org/2001/XMLSchema}boolean" default="false" /&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "nuageType", propOrder = {
    "nom",
    "especes",
    "altitude"
})
public class NuageType {

    @XmlElement(required = true)
    protected String nom;
    @XmlElement(required = true)
    protected EspecesType especes;
    @XmlElement(required = true)
    protected AltitudeType altitude;
    @XmlAttribute(name = "hydrometeore")
    protected Boolean hydrometeore;

    /**
     * Obtient la valeur de la propriété nom.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNom() {
        return nom;
    }

    /**
     * Définit la valeur de la propriété nom.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNom(String value) {
        this.nom = value;
    }

    /**
     * Obtient la valeur de la propriété especes.
     * 
     * @return
     *     possible object is
     *     {@link EspecesType }
     *     
     */
    public EspecesType getEspeces() {
        return especes;
    }

    /**
     * Définit la valeur de la propriété especes.
     * 
     * @param value
     *     allowed object is
     *     {@link EspecesType }
     *     
     */
    public void setEspeces(EspecesType value) {
        this.especes = value;
    }

    /**
     * Obtient la valeur de la propriété altitude.
     * 
     * @return
     *     possible object is
     *     {@link AltitudeType }
     *     
     */
    public AltitudeType getAltitude() {
        return altitude;
    }

    /**
     * Définit la valeur de la propriété altitude.
     * 
     * @param value
     *     allowed object is
     *     {@link AltitudeType }
     *     
     */
    public void setAltitude(AltitudeType value) {
        this.altitude = value;
    }

    /**
     * Obtient la valeur de la propriété hydrometeore.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public boolean isHydrometeore() {
        if (hydrometeore == null) {
            return false;
        } else {
            return hydrometeore;
        }
    }

    /**
     * Définit la valeur de la propriété hydrometeore.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setHydrometeore(Boolean value) {
        this.hydrometeore = value;
    }

}
