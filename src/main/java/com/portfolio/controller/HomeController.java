package com.portfolio.controller;

import com.portfolio.model.Project;
import com.portfolio.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

/**
 * 首頁控制器
 */
@Controller
public class HomeController {

    @Autowired
    private ProjectService projectService;

    /**
     * 首頁
     */
    @GetMapping("/")
    public String home(Model model) {
        List<Project> featuredProjects = projectService.getFeaturedProjects();
        model.addAttribute("featuredProjects", featuredProjects);
        return "index";
    }

    /**
     * 關於頁面
     */
    @GetMapping("/about")
    public String about() {
        return "about";
    }

    /**
     * 聯絡頁面
     */
    @GetMapping("/contact")
    public String contact() {
        return "contact";
    }
}
