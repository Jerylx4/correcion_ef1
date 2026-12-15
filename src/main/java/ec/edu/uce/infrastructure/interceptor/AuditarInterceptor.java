package ec.edu.uce.infrastructure.interceptor;

import java.time.LocalDateTime;

import ec.edu.uce.domain.model.Auditoria;
import ec.edu.uce.domain.repository.AuditoriaRepository;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor
@Auditar
public class AuditarInterceptor {

    @Inject
    private AuditoriaRepository auditoriaRepository;

    @AroundInvoke
    public Object interceptor(InvocationContext context) throws Exception{
        LocalDateTime fechaEjecucion = LocalDateTime.now();

        long init = System.currentTimeMillis();
        Object resultado = context.proceed();
        long fin = System.currentTimeMillis() - init;

        Auditoria a = new Auditoria();
        a.setFechaHoraEjecucion(fechaEjecucion);
        a.setNombreMetodo(context.getMethod().getName());
        a.setTiempoEjecucion(fin);
        auditoriaRepository.insertar(a);

        System.out.println("Auditoria registrada [metodo: " + context.getMethod().getName() +", fecha: " + fechaEjecucion + "]");

        return resultado;
    }
}
