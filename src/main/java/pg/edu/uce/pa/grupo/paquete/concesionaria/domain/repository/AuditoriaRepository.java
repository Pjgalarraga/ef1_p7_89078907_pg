package pg.edu.uce.pa.grupo.paquete.concesionaria.domain.repository;

import pg.edu.uce.pa.grupo.paquete.concesionaria.domain.model.Auditoria;
import pg.edu.uce.pa.grupo.paquete.concesionaria.domain.model.Vehiculo;

public interface AuditoriaRepository {
    public void create(Auditoria auditoria);
}
