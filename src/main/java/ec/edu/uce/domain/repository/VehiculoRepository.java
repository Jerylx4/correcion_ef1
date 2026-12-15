package ec.edu.uce.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.domain.model.Vehiculo;

public interface VehiculoRepository {
    
    public void insertar(Vehiculo vehiculo);

    public Optional<Vehiculo> consultar(Integer id);

    public void actualizar(Vehiculo vehiculo);

    public void eliminar(Integer id);

    public Optional<Vehiculo> buscarPorPlaca(String placa);

    public List<Vehiculo> buscarPorPrecio(Double precio);

    public List<Vehiculo> buscarPorFiltros(String marca, Integer anio, Double precio);
}