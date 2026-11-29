package com.ecomerce.backend_ecomerce.ports.outbound;

import java.io.IOException;

import org.springframework.web.multipart.MultipartFile;

public interface ImageStoragePort {

    String subirImagen(MultipartFile archivo) throws IOException;
}
