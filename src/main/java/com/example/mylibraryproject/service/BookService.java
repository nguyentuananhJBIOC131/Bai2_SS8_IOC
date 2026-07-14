package com.example.mylibraryproject.service;

import com.example.mylibraryproject.dto.BookCreateDTO;
import com.example.mylibraryproject.entity.Book;
import com.example.mylibraryproject.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    // Sử dụng File.separator để tự động tương thích với cả Windows (dùng \) và Linux/macOS (dùng /)
    private final Path rootPath = Paths.get("src", "main", "resources", "uploads");

    public Book createBook(BookCreateDTO dto) {
        String finalUrl = null;

        // Tiến hành xử lý nếu người dùng có upload file ảnh bìa lên
        if (dto.getCoverImage() != null && !dto.getCoverImage().isEmpty()) {
            try {
                // Tự động tạo thư mục "src/main/resources/uploads" nếu chưa tồn tại
                if (!Files.exists(rootPath)) {
                    Files.createDirectories(rootPath);
                }

                MultipartFile file = dto.getCoverImage();

                // Tránh ghi đè trùng tên file bằng cách tạo tên file ngẫu nhiên độc nhất
                String originalFileName = file.getOriginalFilename();
                String uniqueFileName = UUID.randomUUID().toString() + "_" + originalFileName;
                Path targetLocation = this.rootPath.resolve(uniqueFileName);

                // Lưu file vật lý vào ổ đĩa cứng
                Files.copy(file.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);

                // Sử dụng File.separator để ghép chuỗi đường dẫn an toàn không bị lỗi biên dịch "Illegal character"
                finalUrl = "src" + File.separator + "main" + File.separator + "resources" + File.separator + "uploads" + File.separator + uniqueFileName;

            } catch (IOException ex) {
                throw new RuntimeException("Lỗi trong quá trình lưu file ảnh bìa: " + ex.getMessage(), ex);
            }
        }

        // Đổ dữ liệu từ DTO sang Entity Book
        Book book = new Book();
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setStock(dto.getStock());
        book.setCoverUrl(finalUrl);

        // Lưu vào DB PostgreSQL và trả về kết quả
        return bookRepository.save(book);
    }
}