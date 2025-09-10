package item_01_multi_methods_test;

import item_01_multi_methods.java.MultiMethodsJava;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MultiMethodsJavaTest {
    @Test
    public void deveRetornar2PoisJavaEscolheBaseadoTipoDoObjeto() {
        var multiMethods = new MultiMethodsJava();

        Object o = "Object";
        int result = multiMethods.method(o);

        assertEquals(2, result);
    }
}
