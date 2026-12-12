package pg.edu.uce.pa.grupo.paquete.concesionaria.infraestructure.persistence.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import pg.edu.uce.pa.grupo.paquete.concesionaria.domain.model.Vehiculo;
import pg.edu.uce.pa.grupo.paquete.concesionaria.domain.repository.VehiculoRepository;

@ApplicationScoped
public class VehiculoRepositoryImpl implements VehiculoRepository{

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Vehiculo vehiculo) {
        this.entityManager.persist(vehiculo);
        }

    @Override
    public Optional<Vehiculo> read(int id) {
    
        Vehiculo vehiculo = this.entityManager.find(Vehiculo.class, id);

        return Optional.ofNullable(vehiculo);
        
    }

    @Override
    public void update(Vehiculo vehiculo) {
        this.entityManager.merge(vehiculo);
     }

    @Override
    public void delete(int id) {
        Optional<Vehiculo> vehiculo = this.read(id);
    vehiculo.ifPresent(this.entityManager::remove);

    
    }

    @Override
    public Optional<Vehiculo> readByPlaca(String placa) {
    
        TypedQuery<Vehiculo> query = this.entityManager.createQuery("SELECT v FROM Vehiculo v WHERE v.placa = :placa", Vehiculo.class);

        query.setParameter("placa", placa);

        Vehiculo vehiculo=null;

        if(!query.getResultList().isEmpty()){
            vehiculo = query.getResultList().get(0);
        }
        return Optional.ofNullable(vehiculo);
    
    }

    @Override
    public List<Vehiculo> readAllByPrecio(Double precio) {
        TypedQuery<Vehiculo> query = this.entityManager.createNativeQuery("SELECT * FROM vehiculos v WHERE v.vehic_precio > :precio", Vehiculo.class);
        query.setParameter("precio", precio);

        return query.getResultList();
    
    }


 

    @Override
    public List<Vehiculo> readAllFiltros(String marca, String modelo, String año, Double precio) {
        
        CriteriaBuilder myBuilder = this.entityManager.getCriteriaBuilder();

      
        CriteriaQuery<Vehiculo> myQuery = myBuilder.createQuery(Vehiculo.class);

    
        Root<Vehiculo> entidad = myQuery.from(Vehiculo.class);

        List<Predicate> condiciones = new ArrayList<>();

        if(marca != null){

   
        Predicate condicionMarca = myBuilder.equal(entidad.get("marca"), marca);
        condiciones.add(condicionMarca);
        }

        if(modelo != null){
    
        Predicate condicionModelo = myBuilder.like(entidad.get("marca"), "%" + modelo + "%");
        condiciones.add(condicionModelo);
        }

        if(año != null){
    
        Predicate condicionAño= myBuilder.greaterThanOrEqualTo(entidad.get("anioFabricacion"), año);
        condiciones.add(condicionAño);
        }

        
        if(precio <= 0.0){
    
        Predicate condicionPrecio = myBuilder.lessThanOrEqualTo(entidad.get("precio"), precio);
        condiciones.add(condicionPrecio);
        }
     
        myQuery.select(entidad).where(condiciones);

        TypedQuery<Vehiculo> query = this.entityManager.createQuery(myQuery);
        
        return query.getResultList() ;
}

}



