package org.miniproject1.App;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Long>, JpaSpecificationExecutor<Question> {


    List<Question> findByChapter(String chap);



}



//    @Query("""
//        SELECT q
//        FROM Question q
//        WHERE q.year = :year
//        AND q.subject = :subject
//        AND q.chapter = :chapter
//    """)
//    List<Question> search(
//            @Param("year") Integer year,
//            @Param("subject") String subject,
//            @Param("chapter") String chapter
//    );





//    @Query(value = """
//        SELECT *
//        FROM question
//        WHERE exam_year = :year
//        AND subject = :subject
//        AND chapter = :chapter
//    """, nativeQuery = true)
//    List<Question> search(
//            @Param("year") Integer year,
//            @Param("subject") String subject,
//            @Param("chapter") String chapter
//    );

