import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import service.IdentificadorService;

public class IdentificadorServiceTest {
    
    @Test
    public void identificadorValidoTamanhoMaximo() {
        
        IdentificadorService valida = new IdentificadorService();
        
        String identificador = "a12345";

        assertTrue(valida.validaIdentificado(identificador));
    }

    @Test
    public void IdentificadorValidoTamanhoMinimo() {

        IdentificadorService valida = new IdentificadorService();
        
        String identificador = "a1";

        assertTrue(valida.validaIdentificado(identificador));
    }

    @Test
    public void identificadorValidoAlfaNumerico() {
        
        IdentificadorService valida = new IdentificadorService();
        
        String identificador = "a2d8";

        assertTrue(valida.validaIdentificado(identificador));
    }

    @Test
    public void identificadorInvalidoTamanhoMaximo() {

        IdentificadorService valida = new IdentificadorService();

        String identificador = "a12b456";

        assertFalse(valida.validaIdentificado(identificador));
    }

    @Test
    public void identificadorInvalidoTamanhoMinimo() {
        
        IdentificadorService valida = new IdentificadorService();

        String identificador = "a";

        assertFalse(valida.validaIdentificado(identificador));
    }  

    @Test
    public void identificadorInvalidoCaracteresExpeciais() {
        
        IdentificadorService valida = new IdentificadorService();

        String identificador = "a2_";

        assertFalse(valida.validaIdentificado(identificador));
    }

    @Test
    public void identificadorInvalidoEmBranco() {
        
        IdentificadorService valida = new IdentificadorService();

        String identificador = "    ";

        assertFalse(valida.validaIdentificado(identificador));
    }
}
