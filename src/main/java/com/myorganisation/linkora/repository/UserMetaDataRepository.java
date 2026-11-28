package com.myorganisation.linkora.repository;

import com.myorganisation.linkora.entity.UserMetaData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface UserMetaDataRepository extends JpaRepository<UserMetaData, UUID> {
}
