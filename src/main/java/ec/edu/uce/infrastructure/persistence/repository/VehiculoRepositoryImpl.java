package ec.edu.uce.infrastructure.persistence.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import ec.edu.uce.domain.model.Vehiculo;
import ec.edu.uce.domain.repository.VehiculoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class VehiculoRepositoryImpl implements VehiculoRepository{

    @Inject
    private EntityManager entityManager;

    @Override
    public void actualizar(Vehiculo vehiculo) {
        this.entityManager.merge(vehiculo);
    }

    @Override
    public List<Vehiculo> buscarPorFiltros(String marca, Integer anio, Double precio) {
        CriteriaBuilder builder = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Vehiculo> criteriaQuery = builder.createQuery(Vehiculo.class);
        Root<Vehiculo> entidad = criteriaQuery.from(Vehiculo.class);

        List<Predicate> predicados = new ArrayList<>();

        if(marca != null){
        Predicate condicionMarca = builder.equal(entidad.get("marca"), marca);
        predicados.add(condicionMarca);
        }

        if(anio != null){
        Predicate condicionAnio = builder.greaterThanOrEqualTo(entidad.get("anioFabricacion"), anio);
        predicados.add(condicionAnio);
        }

        if(precio != null){
        Predicate condicionPrecio = builder.lessThanOrEqualTo(entidad.get("precio"), precio);
        predicados.add(condicionPrecio);
        }

        criteriaQuery.select(entidad).where(predicados);

        TypedQuery<Vehiculo> query2 = this.entityManager.createQuery(criteriaQuery);
        return query2.getResultList();
    }

    @Override
    public Optional<Vehiculo> buscarPorPlaca(String placa) {
        TypedQuery<Vehiculo> query = this.entityManager
            .createQuery("SELECT v FROM Vehiculo v WHERE v.placa = :placa", Vehiculo.class)
            .setParameter("placa", placa);

        List<Vehiculo> resultados = query.getResultList();

        return resultados.isEmpty() ? Optional.empty() : Optional.ofNullable(resultados.get(0));
    }

    @Override
    public List<Vehiculo> buscarPorPrecio(Double precio) {
        Query query = this.entityManager.createNativeQuery("SELECT * FROM vehiculos v WHERE v.vehi_precio >= :precio", Vehiculo.class)
        .setParameter("precio", precio);

        return query.getResultList();
    }

    @Override
    public Optional<Vehiculo> consultar(Integer id) {
        Vehiculo v1 = this.entityManager.find(Vehiculo.class, id);
        return Optional.ofNullable(v1);
    }

    @Override
    public void eliminar(Integer id) {
        Optional<Vehiculo> v1 = this.consultar(id);
        v1.ifPresent(this.entityManager::remove);
    }

    @Override
    public void insertar(Vehiculo vehiculo) {
        this.entityManager.persist(vehiculo);
    }
    

}
