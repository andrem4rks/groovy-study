package item_01_multi_methods_test

import org.example.item_01_multi_methods.groovy.MultiMethodsGroovy
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test


class MultiMethodsGroovyTest {
    @Test
    void deveRetornar1PoisGroovyEscolheBaseadoNoTipoDoArgumento() {
        var multiMethodsGroovy = new MultiMethodsGroovy();

        Object o = "Result";
        int result = multiMethodsGroovy.method(o);

        Assertions.assertEquals(1, result);
    }
}
