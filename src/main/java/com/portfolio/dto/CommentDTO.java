package com.portfolio.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

/**
 * 留言資料傳輸物件
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CommentDTO {

    @NotBlank(message = "姓名不能為空")
    @Size(max = 50, message = "姓名長度不能超過50字元")
    private String name;

    @NotBlank(message = "Email 不能為空")
    @Email(message = "Email 格式不正確")
    @Size(max = 100, message = "Email 長度不能超過100字元")
    private String email;

    @NotBlank(message = "留言內容不能為空")
    @Size(max = 1000, message = "留言內容長度不能超過1000字元")
    private String content;

    private Long projectId;
}
