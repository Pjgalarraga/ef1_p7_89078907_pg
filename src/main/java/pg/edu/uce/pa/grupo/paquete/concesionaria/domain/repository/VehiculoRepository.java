package pg.edu.uce.pa.grupo.paquete.concesionaria.domain.repository;

import java.util.List;
import java.util.Optional;

import pg.edu.uce.pa.grupo.paquete.concesionaria.domain.model.Vehiculo;

public interface VehiculoRepository {

    public void create(Vehiculo vehiculo);
    public Optional<Vehiculo> read(int id);
    public void update(Vehiculo vehiculo);
    public void delete(int id);

    //Buscar por placa 
    public Optional<Vehiculo> readByPlaca(String placa);

    //Buscar por precio 
    public List<Vehiculo> readAllByPrecio(Double precio);

    public List<Vehiculo> readAllFiltros(String marca, String modelo, String año, Double precio);



}
