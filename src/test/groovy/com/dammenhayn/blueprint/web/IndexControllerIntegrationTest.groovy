package com.dammenhayn.blueprint.web

import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.context.TestPropertySource
import spock.lang.Specification

@SpringBootTest
@TestPropertySource(locations = "classpath:integrationtest.properties")
class IndexControllerIntegrationTest extends Specification {

  def "context loads"() {
    expect:
    true
  }
}
