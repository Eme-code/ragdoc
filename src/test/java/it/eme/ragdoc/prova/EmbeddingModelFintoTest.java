package it.eme.ragdoc.prova;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class EmbeddingModelFintoTest {

    private final EmbeddingModelFinto modello = new EmbeddingModelFinto(3);

    @Test
    void contaGattoUnaVolta() {
        float[] vettore = modello.vettore("il gatto dorme");
        assertThat(vettore).containsExactly(1f, 0f, 0f);
    }
    @Test
    void contaCaneUnaVolta() {
        float[] vettore = modello.vettore("il cane abbaia");
        assertThat(vettore).containsExactly(0f, 1f, 0f);
    }

    @Test
    void contaAutoUnaVolta() {
        float[] vettore = modello.vettore("l'auto corre");
        assertThat(vettore).containsExactly(0f, 0f, 1f);
    }

    @Test
    void senzaParoleChiaveUsaIlValoreDiSicurezza() {
        float[] vettore = modello.vettore("sole e mare");
        assertThat(vettore).containsExactly(0.01f, 0f, 0f);
    }

    @Test
    void contaGattoDueVolte() {
        float[] vettore = modello.vettore("Non dire gatto se non l'hai nel gatto");
        assertThat(vettore).containsExactly(2f, 0f, 0f);
    }

}
