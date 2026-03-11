package br.com.rian.ecommerce.service.aws;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class S3Service {

    private final S3Client s3Client;

    @Value("${aws.bucket}")
    private String bucket;

    @Value("${aws.region}")
    private String region;


    public String uploadFile(MultipartFile file) {

        validateFile(file);

        try {

            String fileName = generateFileName(file.getOriginalFilename());

            PutObjectRequest request = PutObjectRequest.builder()
                    .bucket(bucket)
                    .key(fileName)
                    .contentType(file.getContentType())
                    .build();

            s3Client.putObject(
                    request,
                    RequestBody.fromBytes(file.getBytes())
            );

            return buildUrl(fileName);

        } catch (Exception e) {
            throw new RuntimeException("Erro ao enviar arquivo para S3: " + e.getMessage());
        }
    }


    public String updateFile(String key, MultipartFile file) {

        validateFile(file);

        try {

            PutObjectRequest request = PutObjectRequest.builder()
                    .bucket(bucket)
                    .key(key)
                    .contentType(file.getContentType())
                    .build();

            s3Client.putObject(
                    request,
                    RequestBody.fromBytes(file.getBytes())
            );

            return buildUrl(key);

        } catch (Exception e) {
            throw new RuntimeException("Erro ao atualizar arquivo no S3: " + e.getMessage());
        }
    }


    public void deleteFile(String key) {

        try {

            DeleteObjectRequest request = DeleteObjectRequest.builder()
                    .bucket(bucket)
                    .key(key)
                    .build();

            s3Client.deleteObject(request);

        } catch (Exception e) {
            throw new RuntimeException("Erro ao deletar arquivo do S3: " + e.getMessage());
        }
    }


    public List<String> listAllFiles() {

        ListObjectsV2Request request = ListObjectsV2Request.builder()
                .bucket(bucket)
                .build();

        ListObjectsV2Response response = s3Client.listObjectsV2(request);

        return response.contents()
                .stream()
                .map(S3Object::key)
                .map(this::buildUrl)
                .collect(Collectors.toList());
    }


    private String generateFileName(String originalName) {

        return UUID.randomUUID() + "-" + originalName;
    }


    private String buildUrl(String key) {

        return "https://" +
                bucket +
                ".s3." +
                region +
                ".amazonaws.com/" +
                key;
    }


    private void validateFile(MultipartFile file) {

        if (file == null || file.isEmpty()) {
            throw new RuntimeException("Arquivo inválido");
        }

        String contentType = file.getContentType();

        if (contentType == null ||
                (!contentType.equals("image/jpeg")
                        && !contentType.equals("image/png")
                        && !contentType.equals("image/webp"))) {

            throw new RuntimeException("Formato de imagem não permitido. Use JPEG, PNG ou WEBP.");
        }
    }
}