package org.example.proxies;

import org.example.models.Comment;
import org.springframework.stereotype.Component;

public interface CommentNotificationProxy {
    void sendComment(Comment comment);
}
