package com.portfolio.repository;

import com.portfolio.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 專案資料存取層
 */
@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {

    /**
     * 查詢所有已發布的專案，按顯示順序排序
     */
    List<Project> findByPublishedTrueOrderByDisplayOrderAsc();

    /**
     * 查詢所有精選專案
     */
    List<Project> findByFeaturedTrueAndPublishedTrueOrderByDisplayOrderAsc();

    /**
     * 根據技術棧搜尋專案
     */
    List<Project> findByTechnologiesContainingIgnoreCaseAndPublishedTrue(String technology);

    /**
     * 根據標題或描述搜尋專案
     */
    List<Project> findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCaseAndPublishedTrue(
            String titleKeyword, String descriptionKeyword);
}
