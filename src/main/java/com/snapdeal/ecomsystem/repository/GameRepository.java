package com.snapdeal.ecomsystem.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.snapdeal.ecomsystem.model.Game;

public interface GameRepository extends MongoRepository<Game, String> {
}

