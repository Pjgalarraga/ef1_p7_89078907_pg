package pg.edu.uce.pa.grupo.paquete.concesionaria.infraestructure.interceptor;

import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Auditar
@Interceptor
public class AuditarInterceptor {



    @AroundInvoke
    public Object interceptar(InvocationContext invocationContext)throws Exception{

        Long iniciar = System.currentTimeMillis();
     Object resultado =   invocationContext.proceed();
        Long fin = System.currentTimeMillis();
        return resultado;



    }





}
