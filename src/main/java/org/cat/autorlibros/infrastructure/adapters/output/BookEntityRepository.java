package org.cat.autorlibros.infrastructure.adapters.output;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface BookEntityRepository extends JpaRepository<BookEntity, UUID> {

    @Query("""
            SELECT b
            FROM BookEntity b
            JOIN b.author a
            WHERE (
                LOWER(a.firstName) LIKE LOWER(CONCAT('%', :name, '%'))
                OR LOWER(a.lastName) LIKE LOWER(CONCAT('%', :name, '%'))
                OR LOWER(CONCAT(CONCAT(a.firstName, ' '), a.lastName)) LIKE LOWER(CONCAT('%', :name, '%'))
            )
            AND b.publicationYear = :year
            """)
    List<BookEntity> findByAuthorNameAndYear(
            @Param("name") String name,
            @Param("year") Integer year
    );
}