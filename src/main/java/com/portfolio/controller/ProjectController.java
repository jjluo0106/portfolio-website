package com.portfolio.controller;

import com.portfolio.model.Comment;
import com.portfolio.model.Project;
import com.portfolio.service.CommentService;
import com.portfolio.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * 專案控制器
 */
@Controller
@RequestMapping("/projects")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    @Autowired
    private CommentService commentService;

    /**
     * 專案列表頁
     */
    @GetMapping
    public String listProjects(Model model) {
        List<Project> projects = projectService.getAllPublishedProjects();
        model.addAttribute("projects", projects);
        return "projects/list";
    }

    /**
     * 專案詳情頁
     */
    @GetMapping("/{id}")
    public String projectDetail(@PathVariable Long id, Model model) {
        Project project = projectService.getProjectById(id)
                .orElseThrow(() -> new RuntimeException("專案不存在"));
        
        List<Comment> comments = commentService.getApprovedCommentsByProject(id);
        
        model.addAttribute("project", project);
        model.addAttribute("comments", comments);
        return "projects/detail";
    }

    /**
     * 根據技術棧搜尋專案
     */
    @GetMapping("/search")
    public String searchProjects(@RequestParam String technology, Model model) {
        List<Project> projects = projectService.searchByTechnology(technology);
        model.addAttribute("projects", projects);
        model.addAttribute("searchTechnology", technology);
        return "projects/list";
    }
}
