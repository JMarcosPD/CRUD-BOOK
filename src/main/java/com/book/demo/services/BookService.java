package com.book.demo.services;

import com.book.demo.models.BookModel;
import com.book.demo.repositories.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    public List<BookModel> findAll(){
        return bookRepository.findAll();
    }

    public BookModel criarLivro(BookModel bookModel){
        return bookRepository.save(bookModel);
    }

    public void deletarLivro(Long id){
        bookRepository.deleteById(id);
    }

    public BookModel atualizar(Long id, BookModel bookNew){
        BookModel bookModel = bookRepository.findById(id).get();

        bookModel.setNome(bookNew.getNome());
        bookModel.setAutor(bookNew.getAutor());
        bookModel.setGenero(bookNew.getGenero());

        return bookRepository.save(bookModel);
    }

}
