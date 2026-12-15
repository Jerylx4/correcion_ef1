package ec.edu.uce;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import ec.edu.uce.application.VehiculoService;
import ec.edu.uce.domain.model.Vehiculo;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class App implements QuarkusApplication {

    @Inject
    private VehiculoService vehiculoService;

    public static void main(String... args) {
        Quarkus.run(App.class, args);
    }

    @Override
    public int run(String... args) throws Exception {

        Vehiculo v3 = new Vehiculo();
        v3.setPlaca("LAD-123");
        v3.setMarca("Susuki");
        v3.setPrecio(68000.00);
        v3.setAnioFabricacion(2013);
        v3.setFechaRegistro(LocalDateTime.now());

        Vehiculo v4 = new Vehiculo();
        v4.setPlaca("UOO-996");
        v4.setMarca("Chevrolet");
        v4.setPrecio(95000.00);
        v4.setAnioFabricacion(2024);
        v4.setFechaRegistro(LocalDateTime.now());

        vehiculoService.registrar(v3);
        vehiculoService.registrar(v4);

        vehiculoService.eliminar(1);

        Optional<Vehiculo> v5 = vehiculoService.consultar(3);
        v5.ifPresent(System.out::println);

        Optional<Vehiculo> v6 = vehiculoService.consultarPorPlaca("UOO-996");
        v6.ifPresent(System.out::println);

        Optional<Vehiculo> v7 = vehiculoService.consultarPorPlaca("UOE-996");
        v7.ifPresent(System.out::println);

        List<Vehiculo> l1 = vehiculoService.consultarPorPrecio(10000.00);
        l1.forEach((x) -> System.out.println(x));

        return 0;
    }

}
