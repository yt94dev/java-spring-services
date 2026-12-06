package org.example.services;

import org.example.model.Comment;
import org.example.proxy.CommentNotificationProxy;
import org.example.repositories.CommentRepository;
import org.springframework.stereotype.Component;

@Component
public class CommentService {
    private final CommentNotificationProxy commentNotificationProxy;
    private final CommentRepository dbCommentRepository;

    public CommentService(CommentNotificationProxy commentNotificationProxy, CommentRepository dbCommentRepository) {
        this.commentNotificationProxy = commentNotificationProxy;
        this.dbCommentRepository = dbCommentRepository;
    }

    public void publishComment(Comment comment) {
        commentNotificationProxy.sendCommentNotification(comment);
        dbCommentRepository.storeComment(comment);
    }
}
