package com.portfolio.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

/**
 * 專案資料傳輸物件
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProjectDTO {

    private Long id;

    @NotBlank(message = "專案名稱不能為空")
    @Size(max = 100, message = "專案名稱長度不能超過100字元")
    private String title;

    @NotBlank(message = "專案描述不能為空")
    @Size(max = 500, message = "專案描述長度不能超過500字元")
    private String description;

    private String detailContent;

    @Size(max = 200, message = "技術棧長度不能超過200字元")
    private String technologies;

    @Size(max = 500, message = "專案連結長度不能超過500字元")
    private String projectUrl;

    @Size(max = 500, message = "GitHub 連結長度不能超過500字元")
    private String githubUrl;

    @Size(max = 500, message = "圖片路徑長度不能超過500字元")
    private String imageUrl;

    private Boolean featured = false;

    private Boolean published = true;

    private Integer displayOrder = 0;
}
