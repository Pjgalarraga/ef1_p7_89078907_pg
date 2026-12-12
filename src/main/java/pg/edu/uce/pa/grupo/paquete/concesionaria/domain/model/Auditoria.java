package pg.edu.uce.pa.grupo.paquete.concesionaria.domain.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "auditorias")
public class Auditoria {

    @Id
    @SequenceGenerator(name = "aud_seq", sequenceName = "aud_seq", allocationSize = 1)
    @GeneratedValue(generator = "aud_seq", strategy = GenerationType.SEQUENCE)
    @Column(name = "aud_id")
    private Integer id;


   @Column(name = "aud_nombreMetodo")
    private String nombreMetodo;


    @Column(name = "aud_fechaEjecucion")
    private LocalDateTime fechaEjecucion;

    @Column(name = "aud_tiempo")
    private Long tiempo;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombreMetodo() {
        return nombreMetodo;
    }

    public void setNombreMetodo(String nombreMetodo) {
        this.nombreMetodo = nombreMetodo;
    }

    public LocalDateTime getFechaEjecucion() {
        return fechaEjecucion;
    }

    public void setFechaEjecucion(LocalDateTime fechaEjecucion) {
        this.fechaEjecucion = fechaEjecucion;
    }

    public Long getTiempo() {
        return tiempo;
    }

    public void setTiempo(Long tiempo) {
        this.tiempo = tiempo;
    }

    @Override
    public String toString() {
        return "Auditoria [id=" + id + ", nombreMetodo=" + nombreMetodo + ", fechaEjecucion=" + fechaEjecucion
                + ", tiempo=" + tiempo + "]";
    }

    

}
