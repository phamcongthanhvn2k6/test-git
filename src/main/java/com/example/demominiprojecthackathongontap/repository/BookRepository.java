package com.example.demominiprojecthackathongontap.repository;
import com.example.demominiprojecthackathongontap.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book,Long> {

}
