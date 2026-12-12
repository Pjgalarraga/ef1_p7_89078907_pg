package pg.edu.uce.pa.grupo.paquete;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import pg.edu.uce.pa.grupo.paquete.concesionaria.application.VehiculoService;
import pg.edu.uce.pa.grupo.paquete.concesionaria.domain.model.Vehiculo;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    VehiculoService vehiculoService;


    public static void main(String[] args) {
        io.quarkus.runtime.Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        System.out.println("Iniciando Quarkus.......");

        Vehiculo v1 = new Vehiculo();
        v1.setMarca("KIA");
        v1.setPlaca("PPB-002");
        v1.setAñoFabricacion("2020");
        v1.setFechaRegistro(LocalDateTime.now());
        v1.setPrecio(30000.00);

       // vehiculoService.guardar(v1);

       //Buscar Por Placa JPQL
        Optional<Vehiculo> vehiculoEncontrado = this.vehiculoService.buscarPorPlaca("PPB-001");

        System.out.println("Vehículo encontrado por JPQL " + vehiculoEncontrado);

        
        Optional<Vehiculo> vehiculoEncontrado2 = this.vehiculoService.buscarPorPlaca("PPB-003");

        System.out.println("Vehículo encontrado por JPQL " + vehiculoEncontrado2);

        //Buscar mayores a un precio Native

        List<Vehiculo> listaVehiculos = this.vehiculoService.buscarPorPrecio(20000.00);
        for (Vehiculo vehiculo : listaVehiculos) {
            System.out.println("Vehiculo encontrado por Precio: " + vehiculo);
        }

        //Buscar por Filtro Criteria

        List<Vehiculo> listaVehiculos1 = this.vehiculoService.buscarPorFiltros("KIA", null, null, 0.0);
        for (Vehiculo vehiculo : listaVehiculos1) {
            System.out.println("Vehiculo encontrado por un filtro: " + vehiculo);
        }

          List<Vehiculo> listaVehiculos2 = this.vehiculoService.buscarPorFiltros("KIA", "KIA SOLUTO", null, 0.0);
        for (Vehiculo vehiculo : listaVehiculos2) {
            System.out.println("Vehiculo encontrado por un filtro: " + vehiculo);
        }

          List<Vehiculo> listaVehiculos3 = this.vehiculoService.buscarPorFiltros(null, null, null, 0.0);
        for (Vehiculo vehiculo : listaVehiculos3) {
            System.out.println("Vehiculo encontrado por un filtro: " + vehiculo);
        }







    
        return 0;
    }

}
