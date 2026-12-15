package fr.ece.autoloc;

import fr.ece.autoloc.domain.Contrat;
import fr.ece.autoloc.domain.Paiement;
import fr.ece.autoloc.domain.ModePaiement;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class ContratPaiementTest {

    @PersistenceContext
    private EntityManager entityManager;

    @Test
    void testCascadeAndOrphanRemoval() {

        Contrat contrat = new Contrat();
        contrat.setDateSignature(LocalDate.now());
        contrat.setMontantTotal(new BigDecimal("200.00"));
        contrat.setValide(true);

        Paiement paiement = new Paiement();
        paiement.setMontant(new BigDecimal("100.00"));
        paiement.setDatePaiement(LocalDate.now());
        paiement.setModePaiement(ModePaiement.CARTE);
        paiement.setContrat(contrat);

        contrat.getPaiements().add(paiement);

        // Test cascade persist
        entityManager.persist(contrat);
        entityManager.flush();

        Long paiementId = paiement.getIdPaiement();

        assertNotNull(paiementId);

        entityManager.clear();

        Contrat savedContrat = entityManager.find(
                Contrat.class, contrat.getIdContrat());

        assertNotNull(
                entityManager.find(Paiement.class, paiementId));

        // Test orphan removal
        Paiement savedPaiement = savedContrat.getPaiements().get(0);
        savedContrat.getPaiements().remove(savedPaiement);
        savedPaiement.setContrat(null);

        entityManager.flush();
        entityManager.clear();

        assertNull(
                entityManager.find(Paiement.class, paiementId));

        System.out.println("Cascade persist: PASSED");
        System.out.println("Orphan removal: PASSED");

    }

    @Test
    void testCascadeDelete() {

        Contrat contrat = new Contrat();
        contrat.setDateSignature(LocalDate.now());
        contrat.setMontantTotal(new BigDecimal("200.00"));
        contrat.setValide(true);

        Paiement paiement = new Paiement();
        paiement.setMontant(new BigDecimal("100.00"));
        paiement.setDatePaiement(LocalDate.now());
        paiement.setModePaiement(ModePaiement.CARTE);
        paiement.setContrat(contrat);

        contrat.getPaiements().add(paiement);

        entityManager.persist(contrat);
        entityManager.flush();

        Long contratId = contrat.getIdContrat();
        Long paiementId = paiement.getIdPaiement();

        entityManager.remove(contrat);
        entityManager.flush();
        entityManager.clear();

        assertNull(entityManager.find(Contrat.class, contratId));
        assertNull(entityManager.find(Paiement.class, paiementId));

        System.out.println("Cascade delete: PASSED");
    }
    @Test
    void testFetchStrategy() {

        Contrat contrat = new Contrat();
        contrat.setDateSignature(LocalDate.now());
        contrat.setMontantTotal(new BigDecimal("200.00"));
        contrat.setValide(true);

        Paiement paiement = new Paiement();
        paiement.setMontant(new BigDecimal("100.00"));
        paiement.setDatePaiement(LocalDate.now());
        paiement.setModePaiement(ModePaiement.CARTE);
        paiement.setContrat(contrat);

        contrat.getPaiements().add(paiement);

        entityManager.persist(contrat);
        entityManager.flush();

        Long contratId = contrat.getIdContrat();

        entityManager.clear();

        Contrat savedContrat = entityManager.find(
                Contrat.class, contratId);

        var util = entityManager.getEntityManagerFactory()
                .getPersistenceUnitUtil();

        System.out.println("Payments loaded before access: "
                + util.isLoaded(savedContrat, "paiements"));

        System.out.println("Number of payments: "
                + savedContrat.getPaiements().size());

        System.out.println("Payments loaded after access: "
                + util.isLoaded(savedContrat, "paiements"));
    }
}