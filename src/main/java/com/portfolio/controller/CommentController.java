package com.portfolio.controller;

import com.portfolio.dto.CommentDTO;
import com.portfolio.model.Comment;
import com.portfolio.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.validation.Valid;

/**
 * 留言控制器
 */
@Controller
@RequestMapping("/comments")
public class CommentController {

    @Autowired
    private CommentService commentService;

    /**
     * 提交留言
     */
    @PostMapping
    public String submitComment(@Valid @ModelAttribute CommentDTO commentDTO,
                               BindingResult bindingResult,
                               RedirectAttributes redirectAttributes) {
        
        if (bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute("error", "留言格式不正確，請檢查輸入內容");
            return "redirect:/contact";
        }

        try {
            Comment comment = commentService.createComment(commentDTO);
            redirectAttributes.addFlashAttribute("success", "感謝您的留言！我們會盡快審核並回覆。");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "留言提交失敗：" + e.getMessage());
        }

        if (commentDTO.getProjectId() != null) {
            return "redirect:/projects/" + commentDTO.getProjectId();
        }
        
        return "redirect:/contact";
    }
}
