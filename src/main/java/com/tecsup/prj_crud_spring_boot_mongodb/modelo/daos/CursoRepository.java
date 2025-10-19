package com.tecsup.prj_crud_spring_boot_mongodb.modelo.daos;

import com.tecsup.prj_crud_spring_boot_mongodb.modelo.documents.Curso;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CursoRepository extends MongoRepository<Curso, String> {
}
