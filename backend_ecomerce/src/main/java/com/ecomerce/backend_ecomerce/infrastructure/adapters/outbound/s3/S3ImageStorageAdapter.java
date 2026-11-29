package com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.s3;

import java.io.IOException;
import java.net.URI;
import java.util.Locale;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import com.ecomerce.backend_ecomerce.ports.outbound.ImageStoragePort;

import software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.S3Configuration;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

@Component
@ConditionalOnProperty(name = "storage.provider", havingValue = "s3", matchIfMissing = true)
public class S3ImageStorageAdapter implements ImageStoragePort {

    private final S3Client s3Client;
    private final String bucket;
    private final String publicBaseUrl;

    public S3ImageStorageAdapter(
            @Value("${aws.region:us-east-1}") String region,
            @Value("${aws.s3.endpoint:}") String endpoint,
            @Value("${aws.s3.path-style:false}") boolean pathStyle,
            @Value("${storage.bucket}") String bucket,
            @Value("${storage.public-base-url:}") String publicBaseUrl) {
        var builder = S3Client.builder()
                .region(Region.of(region))
                .credentialsProvider(DefaultCredentialsProvider.create())
                .serviceConfiguration(S3Configuration.builder()
                        .pathStyleAccessEnabled(pathStyle)
                        .build());

        if (endpoint != null && !endpoint.isBlank()) {
            builder.endpointOverride(URI.create(endpoint));
        }

        this.s3Client = builder.build();
        this.bucket = bucket;
        this.publicBaseUrl = quitarBarraFinal(publicBaseUrl);
    }

    @Override
    public String subirImagen(MultipartFile archivo) throws IOException {
        if (archivo == null || archivo.isEmpty()) {
            throw new IllegalArgumentException("El archivo de imagen no puede estar vacio");
        }

        String contentType = archivo.getContentType();
        if (contentType == null || !contentType.toLowerCase(Locale.ROOT).startsWith("image/")) {
            throw new IllegalArgumentException("El archivo debe ser una imagen");
        }

        String key = "productos/" + UUID.randomUUID() + extensionSegura(archivo.getOriginalFilename());
        PutObjectRequest request = PutObjectRequest.builder()
                .bucket(bucket)
                .key(key)
                .contentType(contentType)
                .build();

        s3Client.putObject(request, RequestBody.fromBytes(archivo.getBytes()));

        if (!publicBaseUrl.isBlank()) {
            return publicBaseUrl + "/" + key;
        }
        return s3Client.utilities().getUrl(url -> url.bucket(bucket).key(key)).toExternalForm();
    }

    private String extensionSegura(String nombreOriginal) {
        if (nombreOriginal == null) {
            return "";
        }
        int punto = nombreOriginal.lastIndexOf('.');
        if (punto < 0 || punto == nombreOriginal.length() - 1) {
            return "";
        }
        String extension = nombreOriginal.substring(punto).toLowerCase(Locale.ROOT);
        return extension.matches("\\.(jpg|jpeg|png|gif|webp|avif)") ? extension : "";
    }

    private String quitarBarraFinal(String valor) {
        if (valor == null) {
            return "";
        }
        return valor.replaceAll("/+$", "");
    }
}
