package com.example.notificationservice.api.dto;

public class ProgressEmailRequest {

    private Long userId;
    private String toEmail;
    private String subject;
    private String body;

   public long getUserId() {
       return userId;
   }

   public void setUserId(long userId) {
       this.userId = userId;
   }

    public String getToEmail() {
        return toEmail;
    }

    public void setToEmail(String toEmail) {
        this.toEmail = toEmail;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }
}
