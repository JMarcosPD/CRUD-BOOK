package com.book.demo.controller;

import com.book.demo.models.BookModel;
import com.book.demo.repositories.BookRepository;
import com.book.demo.services.BookService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "/books")

public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping
    public List<BookModel> findAll(){
        return bookService.findAll();
    }
}
