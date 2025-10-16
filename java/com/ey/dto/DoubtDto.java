
package com.ey.dto;

import com.ey.enums.DoubtStatus;

public class DoubtDto {

    private Long id;
    private String subject;
    private String question;
    private String response;
    private Long userId; // student id
    private DoubtStatus status;

    public DoubtDto() {
        super();
    }

    public DoubtDto(Long id, String subject, String question, String response, Long userId, DoubtStatus status) {
        super();
        this.id = id;
        this.subject = subject;
        this.question = question;
        this.response = response;
        this.userId = userId;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getResponse() {
        return response;
    }

    public void setResponse(String response) {
        this.response = response;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public DoubtStatus getStatus() {
        return status;
    }

    public void setStatus(DoubtStatus status) {
        this.status = status;
    }
}

