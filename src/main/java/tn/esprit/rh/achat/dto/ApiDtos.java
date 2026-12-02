package tn.esprit.rh.achat.dto;


import java.util.Date;
import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.rh.achat.entities.CategorieFournisseur;

public final class ApiDtos {
    private ApiDtos() {}

    @Getter
    @Setter
    @NoArgsConstructor
    public static class CategorieProduitDto {
        private Long idCategorieProduit;
        private String codeCategorie;
        private String libelleCategorie;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    public static class StockDto {
        private Long idStock;
        private String libelleStock;
        private Integer qte;
        private Integer qteMin;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    public static class ProduitDto {
        private Long idProduit;
        private String codeProduit;
        private String libelleProduit;
        private float prix;
        private Date dateCreation;
        private Date dateDerniereModification;
        private Long stockId;
        private Long categorieProduitId;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    public static class SecteurActiviteDto {
        private Long idSecteurActivite;
        private String codeSecteurActivite;
        private String libelleSecteurActivite;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    public static class DetailFournisseurDto {
        private Long idDetailFournisseur;
        private String email;
        private Date dateDebutCollaboration;
        private String adresse;
        private String matricule;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    public static class FournisseurDto {
        private Long idFournisseur;
        private String code;
        private String libelle;
        private CategorieFournisseur categorieFournisseur;
        private DetailFournisseurDto detailFournisseur;
        private List<Long> secteurActiviteIds;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    public static class OperateurRequest {
        private Long idOperateur;
        private String nom;
        private String prenom;
        private String password;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    public static class OperateurDto {
        private Long idOperateur;
        private String nom;
        private String prenom;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    public static class DetailFactureDto {
        private Long idDetailFacture;
        private Integer qteCommandee;
        private float prixTotalDetail;
        private Integer pourcentageRemise;
        private float montantRemise;
        private Long produitId;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    public static class FactureDto {
        private Long idFacture;
        private float montantRemise;
        private float montantFacture;
        private Date dateCreationFacture;
        private Date dateDerniereModificationFacture;
        private Boolean archivee;
        private Long fournisseurId;
        private List<DetailFactureDto> detailsFacture;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    public static class ReglementDto {
        private Long idReglement;
        private float montantPaye;
        private float montantRestant;
        private Boolean payee;
        private Date dateReglement;
        private Long factureId;
    }
}