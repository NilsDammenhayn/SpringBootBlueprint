package com.dammenhayn.blueprint.model.repository

import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.context.TestPropertySource
import spock.lang.Specification

@SpringBootTest
@TestPropertySource(locations = "classpath:integrationtest.properties")
class EmployeeRepositoryIT extends Specification {

  def "context loads"() {
  }
}
