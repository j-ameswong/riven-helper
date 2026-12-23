package com.riven.helper.backend;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

class ModularityTests {

	@Test
	void modulesOnlyUseEachOthersNamedInterfaces() {
		ApplicationModules.of(RivenHelperBackendApplication.class).verify();
	}

}
