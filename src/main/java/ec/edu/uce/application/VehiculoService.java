package ec.edu.uce.application;
import java.util.List;
import java.util.Optional;

import ec.edu.uce.domain.model.Vehiculo;
import ec.edu.uce.domain.repository.VehiculoRepository;
import ec.edu.uce.infrastructure.interceptor.Auditar;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class VehiculoService {

    @Inject
    private VehiculoRepository vehiculoRepository;

    @Auditar
    public void registrar(Vehiculo vehiculo){
        this.vehiculoRepository.insertar(vehiculo);
    }

    @Auditar
    public Optional<Vehiculo> consultar(Integer id){
        return this.vehiculoRepository.consultar(id);
    }

    @Auditar
    public void actualizar(Vehiculo vehiculo){
        this.vehiculoRepository.actualizar(vehiculo);
    }

    @Auditar
    public void eliminar(Integer id){   
        this.vehiculoRepository.eliminar(id);
    }

    @Auditar
    public Optional<Vehiculo> consultarPorPlaca(String placa){
        return this.vehiculoRepository.buscarPorPlaca(placa);
    }

    @Auditar
    public List<Vehiculo> consultarPorPrecio(Double precio){
        return this.vehiculoRepository.buscarPorPrecio(precio);
    }

    @Auditar
    public List<Vehiculo> consultarFiltros(String marca, Integer anio, Double precio){
        return this.vehiculoRepository.buscarPorFiltros(marca, anio, precio);
    }
}
