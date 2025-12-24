package com.portfolio.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * 作品專案實體
 */
@Entity
@Table(name = "projects")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "專案名稱不能為空")
    @Size(max = 100, message = "專案名稱長度不能超過100字元")
    @Column(nullable = false, length = 100)
    private String title;

    @NotBlank(message = "專案描述不能為空")
    @Size(max = 500, message = "專案描述長度不能超過500字元")
    @Column(nullable = false, length = 500)
    private String description;

    @Column(columnDefinition = "TEXT")
    private String detailContent;

    @Size(max = 200, message = "技術棧長度不能超過200字元")
    @Column(length = 200)
    private String technologies;

    @Size(max = 500, message = "專案連結長度不能超過500字元")
    @Column(length = 500)
    private String projectUrl;

    @Size(max = 500, message = "GitHub 連結長度不能超過500字元")
    @Column(length = 500)
    private String githubUrl;

    @Size(max = 500, message = "圖片路徑長度不能超過500字元")
    @Column(length = 500)
    private String imageUrl;

    @Column(nullable = false)
    private Boolean featured = false;

    @Column(nullable = false)
    private Boolean published = true;

    @Column(name = "display_order")
    private Integer displayOrder = 0;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
