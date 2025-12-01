package com.sistema.usuarios.pedidoservice.Client;

import com.sistema.usuarios.pedidoservice.Model.ProductoDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;

@FeignClient(name = "producto-service")
public interface ProductoClient {

    @GetMapping("/productos/productos")
    List<ProductoDTO> obtenerProductos();
}