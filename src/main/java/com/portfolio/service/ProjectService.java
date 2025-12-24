package com.portfolio.service;

import com.portfolio.dto.ProjectDTO;
import com.portfolio.model.Project;
import com.portfolio.repository.ProjectRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * 專案業務邏輯服務
 */
@Service
@Transactional
public class ProjectService {

    @Autowired
    private ProjectRepository projectRepository;

    /**
     * 取得所有已發布的專案
     */
    public List<Project> getAllPublishedProjects() {
        return projectRepository.findByPublishedTrueOrderByDisplayOrderAsc();
    }

    /**
     * 取得所有精選專案
     */
    public List<Project> getFeaturedProjects() {
        return projectRepository.findByFeaturedTrueAndPublishedTrueOrderByDisplayOrderAsc();
    }

    /**
     * 根據 ID 取得專案
     */
    public Optional<Project> getProjectById(Long id) {
        return projectRepository.findById(id);
    }

    /**
     * 建立新專案
     */
    public Project createProject(ProjectDTO projectDTO) {
        Project project = new Project();
        BeanUtils.copyProperties(projectDTO, project);
        return projectRepository.save(project);
    }

    /**
     * 更新專案
     */
    public Project updateProject(Long id, ProjectDTO projectDTO) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("專案不存在: " + id));
        
        BeanUtils.copyProperties(projectDTO, project, "id", "createdAt");
        return projectRepository.save(project);
    }

    /**
     * 刪除專案
     */
    public void deleteProject(Long id) {
        projectRepository.deleteById(id);
    }

    /**
     * 根據技術棧搜尋專案
     */
    public List<Project> searchByTechnology(String technology) {
        return projectRepository.findByTechnologiesContainingIgnoreCaseAndPublishedTrue(technology);
    }

    /**
     * 取得所有專案（包含未發布，用於管理後台）
     */
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }
}
