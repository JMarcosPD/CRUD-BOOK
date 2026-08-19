package com.book.demo.controller;

import com.book.demo.models.BookModel;
import com.book.demo.repositories.BookRepository;
import com.book.demo.services.BookService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.awt.print.Book;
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

    @PostMapping
    public BookModel criarLivro(@RequestBody BookModel bookModel){
        return bookService.criarLivro(bookModel);
    }

    @DeleteMapping("/{id}")
    public void deletarId(@PathVariable Long id){
        bookService.deletarLivro(id);
    }

    @PutMapping("/{id}")
    public BookModel atualizar(@PathVariable Long id, @RequestBody BookModel bookModel){
        return bookService.atualizar(id, bookModel);
    }

}
