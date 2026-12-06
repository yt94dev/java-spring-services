package org.example.proxy;

import org.example.model.Comment;
import org.example.repositories.CommentRepository;
import org.springframework.stereotype.Component;

@Component
public class EmailCommentNotificationProxy implements CommentNotificationProxy {
    @Override
    public void sendCommentNotification(Comment comment) {
        System.out.println("Comment notification sent!" + comment.getAuthor());
    }
}
