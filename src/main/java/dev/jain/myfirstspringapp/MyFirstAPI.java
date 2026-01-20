package dev.jain.myfirstspringapp;

import dev.jain.myfirstspringapp.models.Product;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class MyFirstAPI {

    @GetMapping ("/hello")
    public String sayHello(){
        return "Hello bro";
    }

    @GetMapping ("/hello/{name}/{temp}")
    public String sayHello(@PathVariable("name") String name ,@PathVariable("temp") String x){
        return "Hello "+name+" "+x;
    }

    @GetMapping("/{id}")
    public String getProductById(@PathVariable("id") Long id){
        return "Product "+id;
    }

    @PostMapping()
    public String createProduct(@RequestBody Product product){    //req body converts json to java class
        return " Product created ";
    }

}
