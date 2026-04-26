package com.example.Tp2.repository;

import com.example.Tp2.entity.Livre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LivreRepository extends JpaRepository<Livre, String> {

    @Query("SELECT l FROM Livre l LEFT JOIN FETCH l.auteurs WHERE l.isbn = :isbn")
    Optional<Livre> findByIdWithAuteurs(@Param("isbn") String isbn);
}