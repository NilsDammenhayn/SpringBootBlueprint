package com.dammenhayn.blueprint.web

import org.springframework.http.ResponseEntity
import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.GetMapping

@Controller
class IndexController {

  @GetMapping("/test")
  ResponseEntity<Void> test() {
    return ResponseEntity.ok().build()
  }
}
