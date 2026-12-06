package org.example.proxy;

import org.example.model.Comment;

public interface CommentNotificationProxy {
    void sendCommentNotification(Comment comment);
}
