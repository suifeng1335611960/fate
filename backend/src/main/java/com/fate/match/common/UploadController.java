package com.fate.match.common;

import com.fate.match.auth.CurrentUser;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

@RestController
@RequestMapping("/api/uploads")
public class UploadController {
    private static final Set<String> ALLOWED_EXTENSIONS = Set.of("jpg", "jpeg", "png", "webp", "gif");

    private final CurrentUser currentUser;
    private final Path uploadRoot;

    public UploadController(CurrentUser currentUser, @Value("${app.upload.dir:uploads}") String uploadDir) {
        this.currentUser = currentUser;
        this.uploadRoot = Path.of(uploadDir).toAbsolutePath().normalize();
    }

    @PostMapping("/photos")
    public Map<String, String> uploadPhoto(HttpServletRequest request, @RequestParam("file") MultipartFile file) {
        currentUser.require(request);
        if (file.isEmpty()) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "请选择照片");
        }
        String contentType = file.getContentType();
        if (contentType == null || !contentType.startsWith("image/")) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "只能上传图片文件");
        }
        String extension = extension(file.getOriginalFilename());
        if (!ALLOWED_EXTENSIONS.contains(extension)) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "仅支持 jpg、png、webp、gif 图片");
        }
        try {
            Path photoDir = uploadRoot.resolve("photos");
            Files.createDirectories(photoDir);
            String filename = UUID.randomUUID() + "." + extension;
            Path target = photoDir.resolve(filename).normalize();
            file.transferTo(target);
            return Map.of("url", "/uploads/photos/" + filename);
        } catch (IOException exception) {
            throw new ApiException(HttpStatus.INTERNAL_SERVER_ERROR, "照片保存失败");
        }
    }

    private String extension(String filename) {
        if (filename == null || !filename.contains(".")) {
            return "";
        }
        return filename.substring(filename.lastIndexOf('.') + 1).toLowerCase(Locale.ROOT);
    }
}
