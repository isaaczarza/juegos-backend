package com.isaac.juegos

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RestController

@RestController
class ParImparController {

    @GetMapping("/par-impar/{numero}")
    fun parImpar(@PathVariable numero: Int): String {
        return if (numero % 2 == 0) {
            "El número $numero es PAR"
        } else {
            "El número $numero es IMPAR"
        }
    }
}



