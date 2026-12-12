package pg.edu.uce.pa.grupo.paquete.concesionaria.domain.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "vehiculos")
public class Vehiculo {

    @Id
    @SequenceGenerator(name = "vehic_seq", sequenceName = "vehic_seq", allocationSize = 1)
    @GeneratedValue(generator = "vehic_seq", strategy = GenerationType.SEQUENCE)
    @Column(name = "vehic_id")
    private Integer id;

     @Column(name = "vehic_placa")
    private String placa;

     @Column(name = "vehic_marca")
    private String marca;

     @Column(name = "vehic_precio")
    private double precio;

     @Column(name = "vehic_anioFabricacion")
    private String anioFabricacion;

     @Column(name = "vehic_fechaRegistro")
    private LocalDateTime fechaRegistro;


    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getPlaca() {
        return placa;
    }
    public void setPlaca(String placa) {
        this.placa = placa;
    }
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    public String getAñoFabricacion() {
        return anioFabricacion;
    }
    public void setAñoFabricacion(String añoFabricacion) {
        this.anioFabricacion = añoFabricacion;
    }
    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }
    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
    @Override
    public String toString() {
        return "Vehiculo [id=" + id + ", placa=" + placa + ", marca=" + marca + ", precio=" + precio
                + ", añoFabricacion=" + anioFabricacion + ", fechaRegistro=" + fechaRegistro + "]";
    }

    

    

}
