package org.example;

import org.example.config.ProjectConfig;
import org.example.model.Comment;
import org.example.proxy.EmailCommentNotificationProxy;
import org.example.repositories.DBCommentRepository;
import org.example.services.CommentService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class App 
{
    public static void main( String[] args )
    {
        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);
        var CommentService = context.getBean(CommentService.class);
        var comment = new Comment();
        comment.setAuthor("Jeremy");
        comment.setText("its a comment text!");

        CommentService.publishComment(comment);
    }
}
