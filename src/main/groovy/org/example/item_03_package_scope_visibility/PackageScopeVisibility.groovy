package org.example.item_03_package_scope_visibility

import groovy.transform.PackageScope

class PackageScopeVisibility {
    String esseEuPossoAcessar

    @PackageScope String esseEuNaoPosso
}
