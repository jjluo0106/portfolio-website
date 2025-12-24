package com.portfolio.repository;

import com.portfolio.model.Comment;
import com.portfolio.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 留言資料存取層
 */
@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {

    /**
     * 查詢所有已審核的留言
     */
    List<Comment> findByApprovedTrueOrderByCreatedAtDesc();

    /**
     * 查詢特定專案的已審核留言
     */
    List<Comment> findByProjectAndApprovedTrueOrderByCreatedAtDesc(Project project);

    /**
     * 查詢所有待審核的留言
     */
    List<Comment> findByApprovedFalseOrderByCreatedAtDesc();

    /**
     * 統計待審核留言數量
     */
    long countByApprovedFalse();
}
