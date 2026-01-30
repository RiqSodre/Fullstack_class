package com.example.demo.Controllers;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/hello")
public class HelloController {
    
    // FIRST TESTS:
    
    @GetMapping("/teste")
    @ResponseBody
    public String meuEndPoint(){
        return "Hello World!";
    }
    
    @GetMapping("/hello")
    @ResponseBody
    public String hello(){
        return "HELLO World!";
    }
    
    @GetMapping("/world")
    @ResponseBody
    public String world(){
        return "Hello WORLD!";
    }
    
    @PostMapping("/valor/{valor}")
    @ResponseBody
    @ResponseStatus(HttpStatus.CREATED)
    public int retornaValor(@PathVariable int valor)
    {
        return valor;
    }
    
    @PostMapping("/soma/{valor1}")
    @ResponseBody
    @ResponseStatus(HttpStatus.CREATED)
    public int retornaSoma(@PathVariable int valor1, @RequestBody int valor2)
    {
        return valor1 + valor2;
    }
    
    // EXERCÍCIO 1:
    
    @GetMapping("/retornaNome/{valor}")
    @ResponseBody
    @ResponseStatus(HttpStatus.CREATED)
    public String retornaNome(@PathVariable String valor)
    {
        return "Olá "+ valor;
    }
    
    // Não precisa do alerta de erro 400, pois sem as variáveis já é desconsiderado e gera o erro: 404
    @GetMapping("/calc/soma/{valor1}/{valor2}")
    @ResponseBody
    @ResponseStatus(HttpStatus.CREATED)
    public String calcSoma(@PathVariable int valor1,@PathVariable int valor2) 
    {
        return "Resultado: " + (valor1 + valor2);
    }
    
    @GetMapping("/temperatura/convert")
    public double converter(@RequestParam double valor,@RequestParam String de,@RequestParam String para) 
    {
        de = de.toUpperCase();
        para = para.toUpperCase();

        List<String> unidades = List.of("C", "F", "K");

        if (!unidades.contains(de) || !unidades.contains(para)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Unidade inválida. Use apenas C, F ou K"
            );
        }

        double celsius = switch (de) {
            case "C" -> valor;
            case "F" -> (valor - 32) * 5 / 9;
            case "K" -> valor - 273.15;
            default -> 0;
        };

        return switch (para) {
            case "C" -> celsius;
            case "F" -> celsius * 9 / 5 + 32;
            case "K" -> celsius + 273.15;
            default -> 0;
        };
    }


}
