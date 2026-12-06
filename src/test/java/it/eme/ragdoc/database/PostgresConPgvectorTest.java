package it.eme.ragdoc.database;

import it.eme.ragdoc.TestcontainersConfiguration;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Import(TestcontainersConfiguration.class)
class PostgresConPgvectorTest {

    @Autowired
    JdbcTemplate jdbc;

    @Test
    void usaPostgres17ConPgvector() {
        // 1. versione di PostgreSQL
        String versionePg = jdbc.queryForObject("select current_setting('server_version')", String.class);
        assertThat(versionePg).startsWith("17.");
        // 2. estensione vector e sua versione
        jdbc.execute("create extension if not exists vector");
        String versioneVettore = jdbc.queryForObject("select extversion from pg_extension where extname = 'vector'", String.class);
        assertThat(versioneVettore).isEqualTo("0.8.6");
        // 3. ricerca del vettore più vicino
        String idVettoreVicino = jdbc.queryForObject("select id from (values (1, '[1,0,0]'::vector), (2, '[0,1,0]'::vector)) as t(id, v)\n order by v <-> '[0.9,0.1,0]'::vector limit 1", String.class);
        assertThat(idVettoreVicino).isEqualTo("1");
    }
}