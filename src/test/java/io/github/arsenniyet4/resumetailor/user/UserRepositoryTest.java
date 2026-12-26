package io.github.arsenniyet4.resumetailor.user;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import io.github.arsenniyet4.resumetailor.TestcontainersConfiguration;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.context.annotation.Import;
import org.springframework.dao.DataIntegrityViolationException;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Import(TestcontainersConfiguration.class)
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TestEntityManager entityManager;

    @Test
    void savesUserAndDatabaseFillsIdAndCreatedAt() {
        User saved = userRepository.saveAndFlush(
                new User("google-sub-1", "a@example.com", "Alice"));
        entityManager.clear();

        User loaded = userRepository.findById(saved.getId()).orElseThrow();

        assertThat(loaded.getId()).isNotNull();
        assertThat(loaded.getCreatedAt()).isNotNull();
        assertThat(loaded.getEmail()).isEqualTo("a@example.com");
    }

    @Test
    void findsUserByGoogleSub() {
        userRepository.saveAndFlush(new User("google-sub-2", "b@example.com", "Bob"));

        assertThat(userRepository.findByGoogleSub("google-sub-2")).isPresent();
        assertThat(userRepository.findByGoogleSub("no-such-sub")).isEmpty();
    }

    @Test
    void rejectsDuplicateGoogleSub() {
        userRepository.saveAndFlush(new User("google-sub-3", "c@example.com", "Carol"));

        assertThatThrownBy(() ->
                userRepository.saveAndFlush(new User("google-sub-3", "d@example.com", "Dave")))
                .isInstanceOf(DataIntegrityViolationException.class);
    }
}
