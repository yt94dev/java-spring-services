package org.example.proxies;

import org.example.model.Comment;

//Our interface for decoupling dependent classes
public interface CommentNotificationProxy {
    void sendComment(Comment comment);
}
