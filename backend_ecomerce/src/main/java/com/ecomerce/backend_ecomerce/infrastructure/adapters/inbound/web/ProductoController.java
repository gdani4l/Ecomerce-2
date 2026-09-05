package com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web;

import com.ecomerce.backend_ecomerce.domain.models.Producto;
import com.ecomerce.backend_ecomerce.domain.models.ProductoImagen;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.ProductoDetalleDto;
import com.ecomerce.backend_ecomerce.ports.inbound.ObtenerDetalleProductoUseCase;
import com.ecomerce.backend_ecomerce.ports.inbound.ObtenerProductosInicioUseCase;
import com.ecomerce.backend_ecomerce.ports.outbound.ProductoRepositoryPort;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.cloudinary.CloudinaryAdapter;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "http://localhost:4200")
public class ProductoController {

    private final ObtenerProductosInicioUseCase obtenerProductosInicioUseCase;
    private final ObtenerDetalleProductoUseCase obtenerDetalleProductoUseCase;
    private final ProductoRepositoryPort productoRepositoryPort;
    private final CloudinaryAdapter cloudinaryAdapter;

    public ProductoController(ObtenerProductosInicioUseCase obtenerProductosInicioUseCase,
            ObtenerDetalleProductoUseCase obtenerDetalleProductoUseCase,
            ProductoRepositoryPort productoRepositoryPort,
            CloudinaryAdapter cloudinaryAdapter) {
        this.obtenerProductosInicioUseCase = obtenerProductosInicioUseCase;
        this.obtenerDetalleProductoUseCase = obtenerDetalleProductoUseCase;
        this.productoRepositoryPort = productoRepositoryPort;
        this.cloudinaryAdapter = cloudinaryAdapter;
    }

    @GetMapping("/inicio")
    public List<Producto> getProductosInicio() {
        return obtenerProductosInicioUseCase.ejecutar();
    }

    @GetMapping("/detalle/{id}")
    public ResponseEntity<ProductoDetalleDto> obtenerDetalleProducto(@PathVariable Integer id) {
        return ResponseEntity.ok(obtenerDetalleProductoUseCase.ejecutar(id));
    }

    @GetMapping("/filtrar")
    public ResponseEntity<List<Producto>> filtrarProductos(
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) Double precioMax) {
        List<Producto> productos = productoRepositoryPort.buscarPorFiltros(categoria, precioMax);
        return ResponseEntity.ok(productos);
    }

    @GetMapping("/sugerencias")
    public ResponseEntity<List<Producto>> obtenerSugerencias(@RequestParam String nombre) {
        List<Producto> sugerencias = productoRepositoryPort.buscarPorNombreSugerencias(nombre);
        return ResponseEntity.ok(sugerencias);
    }

    @PostMapping(value = "/registrar", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> registrarProducto(
            @RequestParam("idVendedor") Integer idVendedor,
            @RequestParam("idCategoria") Integer idCategoria,
            @RequestParam("nombre") String nombre,
            @RequestParam("descripcion") String descripcion,
            @RequestParam("precio") BigDecimal precio,
            @RequestParam("stock") Integer stock,
            @RequestParam("estado") String estado,
            @RequestParam("foto") MultipartFile foto) {

        try {
            String urlImagenCloudinary = cloudinaryAdapter.subirImagen(foto);

            Producto nuevoProducto = new Producto();
            nuevoProducto.setIdVendedor(idVendedor);
            nuevoProducto.setIdCategoria(idCategoria);
            nuevoProducto.setNombre(nombre);
            nuevoProducto.setDescripcion(descripcion);
            nuevoProducto.setPrecio(precio);
            nuevoProducto.setStock(stock);
            nuevoProducto.setEstado(estado);

            ProductoImagen imagen = new ProductoImagen();
            imagen.setUrlImagen(urlImagenCloudinary);

            List<ProductoImagen> listaImagenes = new ArrayList<>();
            listaImagenes.add(imagen);
            nuevoProducto.setImagenes(listaImagenes);

            return ResponseEntity.status(HttpStatus.CREATED).body(nuevoProducto);

        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al subir la imagen a Cloudinary: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}