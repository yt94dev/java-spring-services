package org.example.repositories;

import org.example.model.Comment;

//Our interface for decoupling dependent classes
public interface CommentRepository {
    void storeComment(Comment comment);
}
