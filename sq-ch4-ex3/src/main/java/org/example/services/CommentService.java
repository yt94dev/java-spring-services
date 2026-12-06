package org.example.services;

import org.example.models.Comment;
import org.example.proxies.CommentNotificationProxy;
import org.example.proxies.EmailCommentNotificationProxy;
import org.example.repositories.CommentRepository;
import org.example.repositories.DbCommentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CommentService {
    @Autowired
    private CommentNotificationProxy commentNotificationProxy;
    @Autowired
    private CommentRepository commentRepository;

//    public CommentService(CommentNotificationProxy commentNotificationProxy, CommentRepository commentRepository) {
//        this.commentNotificationProxy = commentNotificationProxy;
//        this.commentRepository = commentRepository;
//    }

    public void publishComment(Comment comment) {
        commentNotificationProxy.sendComment(comment);
        commentRepository.storeComment(comment);
    }
}
