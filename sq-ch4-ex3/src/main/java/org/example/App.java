package org.example;

import org.example.config.ProjectConfig;
import org.example.models.Comment;
import org.example.services.CommentService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;



public class App 
{
    public static void main( String[] args )
    {
        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);
        var commentService = context.getBean(CommentService.class);
        var comment = new Comment();
        comment.addText("This is comment text");
        comment.addAuthor("Jeremy Clarkson");

        commentService.publishComment(comment);
    }
}
