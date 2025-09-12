package org.example.item_03_package_scope_visibility.outro_escopo

import groovy.transform.CompileStatic
import org.example.item_03_package_scope_visibility.PackageScopeVisibility

class PackageScopeVisibilityAccessTest {

    @CompileStatic // Necessario para simular
    static void main(String[] args) {
        def packageScopeVisibility = new PackageScopeVisibility();

        packageScopeVisibility.esseEuPossoAcessar

//        packageScopeVisibility.esseEuNaoPosso
    }

}
