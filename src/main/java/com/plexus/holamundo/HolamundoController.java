package com.plexus.holamundo;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200")
public class HolamundoController {

    @GetMapping("/hola")
    public String Holamundo() {
        return "Hola mundo desde Spring Boot";
    }

//    @GetMapping("/hola")
//    public HolamundoDto holamundoDto() {
//        Integer suma = 0;
//        suma = 1+1;
//        suma -= 2;
//
//        return new HolamundoDto("Hola mundo"+suma);
//    }
}
