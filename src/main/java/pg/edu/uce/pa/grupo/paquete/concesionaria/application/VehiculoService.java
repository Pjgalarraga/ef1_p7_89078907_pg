package pg.edu.uce.pa.grupo.paquete.concesionaria.application;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pg.edu.uce.pa.grupo.paquete.concesionaria.domain.model.Vehiculo;
import pg.edu.uce.pa.grupo.paquete.concesionaria.domain.repository.VehiculoRepository;

@Transactional
@ApplicationScoped
public class VehiculoService {

    @Inject
    VehiculoRepository vehiculoRepository;

    public void guardar(Vehiculo vehiculo){
        this.vehiculoRepository.create(vehiculo);
    }

    public Optional<Vehiculo> buscar(int id){
        return this.vehiculoRepository.read(id);
    }

    public void actualizar(Vehiculo vehiculo){
        this.vehiculoRepository.update(vehiculo);
    }

    public void eliminar(int id){
        this.vehiculoRepository.delete(id);
    }

    public Optional<Vehiculo> buscarPorPlaca(String placa){
        return this.vehiculoRepository.readByPlaca(placa);

    }

    public List<Vehiculo> buscarPorPrecio(Double precio){
        return this.vehiculoRepository.readAllByPrecio(precio);
    }

    
    public List<Vehiculo> buscarPorFiltros(String marca, String modelo, String año, Double precio){
        return this.vehiculoRepository.readAllFiltros(marca, modelo, año, precio);
    }


}
