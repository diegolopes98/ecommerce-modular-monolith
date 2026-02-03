@ApplicationModule(
    displayName = "Infrastructure",
    allowedDependencies = {
            "accountsquery::domain",
            "accountsquery::driver",
            "catalogquery::domain",
            "catalogquery::driver",
            "catalogquery::driven"
    }
)
package dev.diegolopes.ecommerce.infrastructure;

import org.springframework.modulith.ApplicationModule;
