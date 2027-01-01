package org.miniproject1.users;

import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.Repository;

public interface userRepository extends JpaRepository<users, Long> {

    users findByUsername(String username);

    users findByGoogleId(String googleId);

    users findByEmail(String email);
}
