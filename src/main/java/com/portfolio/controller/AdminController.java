package com.portfolio.controller;

import com.portfolio.dto.ProjectDTO;
import com.portfolio.model.Comment;
import com.portfolio.model.Project;
import com.portfolio.service.CommentService;
import com.portfolio.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.validation.Valid;
import java.util.List;

/**
 * 管理後台控制器
 */
@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private ProjectService projectService;

    @Autowired
    private CommentService commentService;

    /**
     * 管理後台首頁
     */
    @GetMapping
    public String adminHome(Model model) {
        long pendingCommentsCount = commentService.getPendingCommentsCount();
        model.addAttribute("pendingCommentsCount", pendingCommentsCount);
        return "admin/index";
    }

    /**
     * 專案管理列表
     */
    @GetMapping("/projects")
    public String manageProjects(Model model) {
        List<Project> projects = projectService.getAllProjects();
        model.addAttribute("projects", projects);
        return "admin/projects";
    }

    /**
     * 新增專案表單
     */
    @GetMapping("/projects/new")
    public String newProjectForm(Model model) {
        model.addAttribute("projectDTO", new ProjectDTO());
        return "admin/project-form";
    }

    /**
     * 編輯專案表單
     */
    @GetMapping("/projects/edit/{id}")
    public String editProjectForm(@PathVariable Long id, Model model) {
        Project project = projectService.getProjectById(id)
                .orElseThrow(() -> new RuntimeException("專案不存在"));
        
        ProjectDTO projectDTO = new ProjectDTO();
        projectDTO.setId(project.getId());
        projectDTO.setTitle(project.getTitle());
        projectDTO.setDescription(project.getDescription());
        projectDTO.setDetailContent(project.getDetailContent());
        projectDTO.setTechnologies(project.getTechnologies());
        projectDTO.setProjectUrl(project.getProjectUrl());
        projectDTO.setGithubUrl(project.getGithubUrl());
        projectDTO.setImageUrl(project.getImageUrl());
        projectDTO.setFeatured(project.getFeatured());
        projectDTO.setPublished(project.getPublished());
        projectDTO.setDisplayOrder(project.getDisplayOrder());
        
        model.addAttribute("projectDTO", projectDTO);
        return "admin/project-form";
    }

    /**
     * 儲存專案
     */
    @PostMapping("/projects/save")
    public String saveProject(@Valid @ModelAttribute ProjectDTO projectDTO,
                             BindingResult bindingResult,
                             RedirectAttributes redirectAttributes) {
        
        if (bindingResult.hasErrors()) {
            return "admin/project-form";
        }

        try {
            if (projectDTO.getId() == null) {
                projectService.createProject(projectDTO);
                redirectAttributes.addFlashAttribute("success", "專案建立成功！");
            } else {
                projectService.updateProject(projectDTO.getId(), projectDTO);
                redirectAttributes.addFlashAttribute("success", "專案更新成功！");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "操作失敗：" + e.getMessage());
        }

        return "redirect:/admin/projects";
    }

    /**
     * 刪除專案
     */
    @PostMapping("/projects/delete/{id}")
    public String deleteProject(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            projectService.deleteProject(id);
            redirectAttributes.addFlashAttribute("success", "專案刪除成功！");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "刪除失敗：" + e.getMessage());
        }
        return "redirect:/admin/projects";
    }

    /**
     * 留言管理列表
     */
    @GetMapping("/comments")
    public String manageComments(Model model) {
        List<Comment> pendingComments = commentService.getPendingComments();
        List<Comment> approvedComments = commentService.getAllApprovedComments();
        
        model.addAttribute("pendingComments", pendingComments);
        model.addAttribute("approvedComments", approvedComments);
        return "admin/comments";
    }

    /**
     * 審核留言
     */
    @PostMapping("/comments/approve/{id}")
    public String approveComment(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            commentService.approveComment(id);
            redirectAttributes.addFlashAttribute("success", "留言審核通過！");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "審核失敗：" + e.getMessage());
        }
        return "redirect:/admin/comments";
    }

    /**
     * 刪除留言
     */
    @PostMapping("/comments/delete/{id}")
    public String deleteComment(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            commentService.deleteComment(id);
            redirectAttributes.addFlashAttribute("success", "留言刪除成功！");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "刪除失敗：" + e.getMessage());
        }
        return "redirect:/admin/comments";
    }
}
