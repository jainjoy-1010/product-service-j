package dev.jain.myfirstspringapp.Controller;

import dev.jain.myfirstspringapp.dto.CreateProductRequestDto;
import dev.jain.myfirstspringapp.dto.CreateProductResponseDto;
import dev.jain.myfirstspringapp.dto.ProductResponseDto;
import dev.jain.myfirstspringapp.exception.ProductNotFoundException;
import dev.jain.myfirstspringapp.models.Product;
import dev.jain.myfirstspringapp.services.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/try")
public class ProductController {

    private ProductService productService;

    ProductController(ProductService productService) {
        this.productService = productService;
    }

    //create 1
    @PostMapping()
    public String postProduct(@RequestBody Product product){
        return "product posted";
    }

    //create 2
    @PostMapping("/post")
    public CreateProductResponseDto createProduct (@RequestBody CreateProductRequestDto requestDto){
        CreateProductResponseDto responseDto = new CreateProductResponseDto();

        Product product = productService.createProduct(
                requestDto.getName(),
                requestDto.getDescription(),
                requestDto.getPrice(),
                requestDto.getCategory());

        responseDto.setProductId(product.getId());
        responseDto.setName(product.getName());
        responseDto.setDescription(product.getDescription());
        responseDto.setPrice(product.getPrice());
        responseDto.setCategory(product.getCategory());
        return responseDto;
    }

    //read 1
    @GetMapping("/id/{id}")
    public ProductResponseDto getProductById (@PathVariable Long id){
        ProductResponseDto responseDto = new ProductResponseDto();
        Product product = productService.getProductById(id);

        responseDto.setProductId(product.getId());
        responseDto.setName(product.getName());
        responseDto.setDescription(product.getDescription());
        responseDto.setPrice(product.getPrice());
        responseDto.setCategory(product.getCategory());

        return responseDto;
    }

    //read 2
    @GetMapping("/products")
    public List<ProductResponseDto> getAllProducts(){

        List<ProductResponseDto> responseDto = new ArrayList<>();

        List<Product> products = productService.getAllProducts();

        for (Product product : products){
            ProductResponseDto productResponseDto = new ProductResponseDto();

            productResponseDto.setProductId(product.getId());
            productResponseDto.setName(product.getName());
            productResponseDto.setDescription(product.getDescription());
            productResponseDto.setPrice(product.getPrice());
            productResponseDto.setCategory(product.getCategory());

            responseDto.add(productResponseDto);
        }
        return responseDto;
    }

    //update
    @PutMapping("/{id}")
    public ProductResponseDto putProduct(@PathVariable ("id") Long id,
                                         @RequestBody CreateProductRequestDto requestDto)
            throws ProductNotFoundException {

        ProductResponseDto responseDto = new ProductResponseDto();
        Product product = productService.updateProduct(
                id,
                requestDto.getName(),
                requestDto.getDescription(),
                requestDto.getPrice(),
                requestDto.getCategory()
        );

        responseDto.setProductId(product.getId());
        responseDto.setName(product.getName());
        responseDto.setDescription(product.getDescription());
        responseDto.setPrice(product.getPrice());
        responseDto.setCategory(product.getCategory());


        return responseDto;
    }

    //delete
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable("id") Long id){
        productService.deleteProduct(id);
        return "product deleted";
    }


    @PatchMapping("{id}")
    public ProductResponseDto getPartialUpdateProduct(@PathVariable Long id ,
                                                      @RequestBody CreateProductRequestDto requestDto) throws ProductNotFoundException {
        ProductResponseDto responseDto = new ProductResponseDto();

        Product product = productService.partialUpdate(
                id,
                requestDto.getName(),
                requestDto.getDescription(),
                requestDto.getPrice(),
                requestDto.getCategory()
        );
        responseDto.setProductId(product.getId());
        responseDto.setName(product.getName());
        responseDto.setDescription(product.getDescription());
        responseDto.setPrice(product.getPrice());
        responseDto.setCategory(product.getCategory());

        return responseDto;

    }

}
