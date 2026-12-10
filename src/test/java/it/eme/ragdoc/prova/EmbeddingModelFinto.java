package it.eme.ragdoc.prova;

import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.embedding.EmbeddingRequest;
import org.springframework.ai.embedding.EmbeddingResponse;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EmbeddingModelFinto implements EmbeddingModel {

    private int dimensioni;

    public EmbeddingModelFinto(int dimensioni) {
        this.dimensioni = dimensioni;
    }

    float[] vettore(String testo) {
        float[] vettore = new float[this.dimensioni];
        int quanteSono0 = 0;
        Map<Integer, String> paroleDaCercare = new HashMap<Integer, String>();
        paroleDaCercare.put(0, "gatto");
        paroleDaCercare.put(1, "cane");
        paroleDaCercare.put(2, "auto");
        for (int i=0; i<vettore.length; i++) {
            vettore[i] = occorrenze(testo, paroleDaCercare.get(i));
            if (vettore[i] == 0) quanteSono0++;
        }
        if (quanteSono0 == vettore.length) vettore[0] = 0.01F;
        return vettore;
    }

    private int occorrenze(String testo, String parola) {
        int occorrenze = 0;
        String[] parole = testo.toLowerCase().split("\\P{L}+");
        for(String parolaTrovata : parole) {
            if (parolaTrovata.equals(parola)) occorrenze++;
        }
        return occorrenze;
    }

    @Override
    public EmbeddingResponse call(EmbeddingRequest request) {
        List<String> testi = request.getInstructions();

        return null;
    }

    @Override
    public float[] embed(Document document) {
        return new float[0];
    }
}
