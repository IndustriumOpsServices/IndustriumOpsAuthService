package com.industriumAuthentication.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.industriumAuthentication.entities.AuthRefreshTokenEntity;

public interface AuthRefreshTokenRepository extends JpaRepository<AuthRefreshTokenEntity, Long>{

}
