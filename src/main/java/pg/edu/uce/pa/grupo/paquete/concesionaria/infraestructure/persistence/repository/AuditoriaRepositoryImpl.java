package pg.edu.uce.pa.grupo.paquete.concesionaria.infraestructure.persistence.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import pg.edu.uce.pa.grupo.paquete.concesionaria.domain.model.Auditoria;
import pg.edu.uce.pa.grupo.paquete.concesionaria.domain.repository.AuditoriaRepository;

@ApplicationScoped
@Transactional
public class AuditoriaRepositoryImpl implements AuditoriaRepository {
@Inject
private EntityManager entityManager;


    @Override
    public void create(Auditoria auditoria) {
      this.entityManager.persist(auditoria);
    
    }

}
