package com.portfolio.service;

import com.portfolio.dto.CommentDTO;
import com.portfolio.model.Comment;
import com.portfolio.model.Project;
import com.portfolio.repository.CommentRepository;
import com.portfolio.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * 留言業務邏輯服務
 */
@Service
@Transactional
public class CommentService {

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private ProjectRepository projectRepository;

    /**
     * 取得所有已審核的留言
     */
    public List<Comment> getAllApprovedComments() {
        return commentRepository.findByApprovedTrueOrderByCreatedAtDesc();
    }

    /**
     * 取得特定專案的已審核留言
     */
    public List<Comment> getApprovedCommentsByProject(Long projectId) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("專案不存在: " + projectId));
        return commentRepository.findByProjectAndApprovedTrueOrderByCreatedAtDesc(project);
    }

    /**
     * 建立新留言
     */
    public Comment createComment(CommentDTO commentDTO) {
        Comment comment = new Comment();
        comment.setName(commentDTO.getName());
        comment.setEmail(commentDTO.getEmail());
        comment.setContent(commentDTO.getContent());
        comment.setApproved(false); // 預設待審核

        if (commentDTO.getProjectId() != null) {
            Project project = projectRepository.findById(commentDTO.getProjectId())
                    .orElseThrow(() -> new RuntimeException("專案不存在: " + commentDTO.getProjectId()));
            comment.setProject(project);
        }

        return commentRepository.save(comment);
    }

    /**
     * 審核留言
     */
    public Comment approveComment(Long id) {
        Comment comment = commentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("留言不存在: " + id));
        comment.setApproved(true);
        return commentRepository.save(comment);
    }

    /**
     * 刪除留言
     */
    public void deleteComment(Long id) {
        commentRepository.deleteById(id);
    }

    /**
     * 取得所有待審核的留言
     */
    public List<Comment> getPendingComments() {
        return commentRepository.findByApprovedFalseOrderByCreatedAtDesc();
    }

    /**
     * 取得待審核留言數量
     */
    public long getPendingCommentsCount() {
        return commentRepository.countByApprovedFalse();
    }

    /**
     * 根據 ID 取得留言
     */
    public Optional<Comment> getCommentById(Long id) {
        return commentRepository.findById(id);
    }
}
