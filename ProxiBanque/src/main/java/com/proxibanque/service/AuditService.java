package com.proxibanque.service;

import com.proxibanque.model.*;
import java.util.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuditService {
    public static final double DEBIT_MAX_PARTICULIER = 5_000;
    public static final double DEBIT_MAX_ENTREPRISE = 50_000;

    public record Anomalie(Client client, Compte compte, String message) {}

    @Transactional(readOnly = true)
    public List<Anomalie> auditer(Agence agence) {
        List<Anomalie> res = new ArrayList<>();
        for (Conseiller co : agence.getConseillers())
            for (Client cl : co.getClients())
                for (Compte c : new Compte[] { cl.getCompteCourant(), cl.getCompteEpargne() }) {
                    if (c == null) continue;
                    double max = cl.getType() == TypeClient.PARTICULIER ? DEBIT_MAX_PARTICULIER : DEBIT_MAX_ENTREPRISE;
                    if (c.getSolde() < -max)
                        res.add(new Anomalie(cl, c, "Débiteur de plus de " + (long) max + " € (solde " + c.getSolde() + ")"));
                }
        return res;
    }
}
