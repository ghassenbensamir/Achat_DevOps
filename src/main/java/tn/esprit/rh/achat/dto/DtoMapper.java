package tn.esprit.rh.achat.dto;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import tn.esprit.rh.achat.dto.ApiDtos.CategorieProduitDto;
import tn.esprit.rh.achat.dto.ApiDtos.DetailFactureDto;
import tn.esprit.rh.achat.dto.ApiDtos.DetailFournisseurDto;
import tn.esprit.rh.achat.dto.ApiDtos.FactureDto;
import tn.esprit.rh.achat.dto.ApiDtos.FournisseurDto;
import tn.esprit.rh.achat.dto.ApiDtos.OperateurDto;
import tn.esprit.rh.achat.dto.ApiDtos.OperateurRequest;
import tn.esprit.rh.achat.dto.ApiDtos.ProduitDto;
import tn.esprit.rh.achat.dto.ApiDtos.ReglementDto;
import tn.esprit.rh.achat.dto.ApiDtos.SecteurActiviteDto;
import tn.esprit.rh.achat.dto.ApiDtos.StockDto;
import tn.esprit.rh.achat.entities.CategorieProduit;
import tn.esprit.rh.achat.entities.DetailFacture;
import tn.esprit.rh.achat.entities.DetailFournisseur;
import tn.esprit.rh.achat.entities.Facture;
import tn.esprit.rh.achat.entities.Fournisseur;
import tn.esprit.rh.achat.entities.Operateur;
import tn.esprit.rh.achat.entities.Produit;
import tn.esprit.rh.achat.entities.Reglement;
import tn.esprit.rh.achat.entities.SecteurActivite;
import tn.esprit.rh.achat.entities.Stock;

public final class DtoMapper {
    private DtoMapper() {}

    private static <T> List<T> getList(List<T> values) {
        return values == null ? new ArrayList<T>() : values;
    }

    public static CategorieProduitDto toDto(CategorieProduit entity) {
        if (entity == null) return null;

        CategorieProduitDto dto = new CategorieProduitDto();
        dto.setIdCategorieProduit(entity.getIdCategorieProduit());
        dto.setCodeCategorie(entity.getCodeCategorie());
        dto.setLibelleCategorie(entity.getLibelleCategorie());
        return dto;
    }

    public static CategorieProduit toEntity(CategorieProduitDto dto) {
        if (dto == null) return null;

        CategorieProduit entity = new CategorieProduit();
        entity.setIdCategorieProduit(dto.getIdCategorieProduit());
        entity.setCodeCategorie(dto.getCodeCategorie());
        entity.setLibelleCategorie(dto.getLibelleCategorie());
        return entity;
    }

    public static StockDto toDto(Stock entity) {
        if (entity == null) return null;

        StockDto dto = new StockDto();
        dto.setIdStock(entity.getIdStock());
        dto.setLibelleStock(entity.getLibelleStock());
        dto.setQte(entity.getQte());
        dto.setQteMin(entity.getQteMin());
        return dto;
    }

    public static Stock toEntity(StockDto dto) {
        if (dto == null) return null;

        Stock entity = new Stock();
        entity.setIdStock(dto.getIdStock());
        entity.setLibelleStock(dto.getLibelleStock());
        entity.setQte(dto.getQte());
        entity.setQteMin(dto.getQteMin());
        return entity;
    }

    public static ProduitDto toDto(Produit entity) {
        if (entity == null) return null;

        ProduitDto dto = new ProduitDto();
        dto.setIdProduit(entity.getIdProduit());
        dto.setCodeProduit(entity.getCodeProduit());
        dto.setLibelleProduit(entity.getLibelleProduit());
        dto.setPrix(entity.getPrix());
        dto.setDateCreation(entity.getDateCreation());
        dto.setDateDerniereModification(entity.getDateDerniereModification());
        dto.setStockId(entity.getStock() == null
                ? null : entity.getStock().getIdStock());
        dto.setCategorieProduitId(entity.getCategorieProduit() == null
                ? null : entity.getCategorieProduit().getIdCategorieProduit());
        return dto;
    }

    public static Produit toEntity(ProduitDto dto) {
        if (dto == null) return null;

        Produit entity = new Produit();
        entity.setIdProduit(dto.getIdProduit());
        entity.setCodeProduit(dto.getCodeProduit());
        entity.setLibelleProduit(dto.getLibelleProduit());
        entity.setPrix(dto.getPrix());
        entity.setDateCreation(dto.getDateCreation());
        entity.setDateDerniereModification(dto.getDateDerniereModification());

        if (dto.getStockId() != null) {
            Stock stock = new Stock();
            stock.setIdStock(dto.getStockId());
            entity.setStock(stock);
        }

        if (dto.getCategorieProduitId() != null) {
            CategorieProduit categorie = new CategorieProduit();
            categorie.setIdCategorieProduit(dto.getCategorieProduitId());
            entity.setCategorieProduit(categorie);
        }

        return entity;
    }

    public static SecteurActiviteDto toDto(SecteurActivite entity) {
        if (entity == null) return null;

        SecteurActiviteDto dto = new SecteurActiviteDto();
        dto.setIdSecteurActivite(entity.getIdSecteurActivite());
        dto.setCodeSecteurActivite(entity.getCodeSecteurActivite());
        dto.setLibelleSecteurActivite(entity.getLibelleSecteurActivite());
        return dto;
    }

    public static SecteurActivite toEntity(SecteurActiviteDto dto) {
        if (dto == null) return null;

        SecteurActivite entity = new SecteurActivite();
        entity.setIdSecteurActivite(dto.getIdSecteurActivite());
        entity.setCodeSecteurActivite(dto.getCodeSecteurActivite());
        entity.setLibelleSecteurActivite(dto.getLibelleSecteurActivite());
        return entity;
    }

    public static DetailFournisseurDto toDto(DetailFournisseur entity) {
        if (entity == null) return null;

        DetailFournisseurDto dto = new DetailFournisseurDto();
        dto.setIdDetailFournisseur(entity.getIdDetailFournisseur());
        dto.setEmail(entity.getEmail());
        dto.setDateDebutCollaboration(entity.getDateDebutCollaboration());
        dto.setAdresse(entity.getAdresse());
        dto.setMatricule(entity.getMatricule());
        return dto;
    }

    public static DetailFournisseur toEntity(DetailFournisseurDto dto) {
        if (dto == null) return null;

        DetailFournisseur entity = new DetailFournisseur();
        entity.setIdDetailFournisseur(dto.getIdDetailFournisseur());
        entity.setEmail(dto.getEmail());
        entity.setDateDebutCollaboration(dto.getDateDebutCollaboration());
        entity.setAdresse(dto.getAdresse());
        entity.setMatricule(dto.getMatricule());
        return entity;
    }

    public static FournisseurDto toDto(Fournisseur entity) {
        if (entity == null) return null;

        FournisseurDto dto = new FournisseurDto();
        dto.setIdFournisseur(entity.getIdFournisseur());
        dto.setCode(entity.getCode());
        dto.setLibelle(entity.getLibelle());
        dto.setCategorieFournisseur(entity.getCategorieFournisseur());
        dto.setDetailFournisseur(toDto(entity.getDetailFournisseur()));

        List<Long> secteurIds = new ArrayList<Long>();
        if (entity.getSecteurActivites() != null) {
            for (SecteurActivite secteur : entity.getSecteurActivites()) {
                secteurIds.add(secteur.getIdSecteurActivite());
            }
        }
        dto.setSecteurActiviteIds(secteurIds);
        return dto;
    }

    public static Fournisseur toEntity(FournisseurDto dto) {
        if (dto == null) return null;

        Fournisseur entity = new Fournisseur();
        entity.setIdFournisseur(dto.getIdFournisseur());
        entity.setCode(dto.getCode());
        entity.setLibelle(dto.getLibelle());
        entity.setCategorieFournisseur(dto.getCategorieFournisseur());

        DetailFournisseur detail = toEntity(dto.getDetailFournisseur());
        if (detail != null) {
            detail.setFournisseur(entity);
            entity.setDetailFournisseur(detail);
        }

        Set<SecteurActivite> secteurs = new HashSet<SecteurActivite>();
        for (Long id : getList(dto.getSecteurActiviteIds())) {
            if (id != null) {
                SecteurActivite secteur = new SecteurActivite();
                secteur.setIdSecteurActivite(id);
                secteurs.add(secteur);
            }
        }
        entity.setSecteurActivites(secteurs);
        return entity;
    }

    public static OperateurDto toDto(Operateur entity) {
        if (entity == null) return null;

        OperateurDto dto = new OperateurDto();
        dto.setIdOperateur(entity.getIdOperateur());
        dto.setNom(entity.getNom());
        dto.setPrenom(entity.getPrenom());
        return dto;
    }

    public static Operateur toEntity(OperateurRequest dto) {
        if (dto == null) return null;

        Operateur entity = new Operateur();
        entity.setIdOperateur(dto.getIdOperateur());
        entity.setNom(dto.getNom());
        entity.setPrenom(dto.getPrenom());
        entity.setPassword(dto.getPassword());
        return entity;
    }

    public static DetailFactureDto toDto(DetailFacture entity) {
        if (entity == null) return null;

        DetailFactureDto dto = new DetailFactureDto();
        dto.setIdDetailFacture(entity.getIdDetailFacture());
        dto.setQteCommandee(entity.getQteCommandee());
        dto.setPrixTotalDetail(entity.getPrixTotalDetail());
        dto.setPourcentageRemise(entity.getPourcentageRemise());
        dto.setMontantRemise(entity.getMontantRemise());
        dto.setProduitId(entity.getProduit() == null
                ? null : entity.getProduit().getIdProduit());
        return dto;
    }

    public static DetailFacture toEntity(DetailFactureDto dto) {
        if (dto == null) return null;

        DetailFacture entity = new DetailFacture();
        entity.setIdDetailFacture(dto.getIdDetailFacture());
        entity.setQteCommandee(dto.getQteCommandee());
        entity.setPrixTotalDetail(dto.getPrixTotalDetail());
        entity.setPourcentageRemise(dto.getPourcentageRemise());
        entity.setMontantRemise(dto.getMontantRemise());

        if (dto.getProduitId() != null) {
            Produit produit = new Produit();
            produit.setIdProduit(dto.getProduitId());
            entity.setProduit(produit);
        }

        return entity;
    }

    public static FactureDto toDto(Facture entity) {
        if (entity == null) return null;

        FactureDto dto = new FactureDto();
        dto.setIdFacture(entity.getIdFacture());
        dto.setMontantRemise(entity.getMontantRemise());
        dto.setMontantFacture(entity.getMontantFacture());
        dto.setDateCreationFacture(entity.getDateCreationFacture());
        dto.setDateDerniereModificationFacture(
                entity.getDateDerniereModificationFacture());
        dto.setArchivee(entity.getArchivee());
        dto.setFournisseurId(entity.getFournisseur() == null
                ? null : entity.getFournisseur().getIdFournisseur());

        List<DetailFactureDto> details = new ArrayList<DetailFactureDto>();
        if (entity.getDetailsFacture() != null) {
            for (DetailFacture detail : entity.getDetailsFacture()) {
                details.add(toDto(detail));
            }
        }
        dto.setDetailsFacture(details);
        return dto;
    }

    public static Facture toEntity(FactureDto dto) {
        if (dto == null) return null;

        Facture entity = new Facture();
        entity.setIdFacture(dto.getIdFacture());
        entity.setMontantRemise(dto.getMontantRemise());
        entity.setMontantFacture(dto.getMontantFacture());
        entity.setDateCreationFacture(dto.getDateCreationFacture());
        entity.setDateDerniereModificationFacture(
                dto.getDateDerniereModificationFacture());
        entity.setArchivee(dto.getArchivee());

        if (dto.getFournisseurId() != null) {
            Fournisseur fournisseur = new Fournisseur();
            fournisseur.setIdFournisseur(dto.getFournisseurId());
            entity.setFournisseur(fournisseur);
        }

        Set<DetailFacture> details = new HashSet<DetailFacture>();
        for (DetailFactureDto detailDto : getList(dto.getDetailsFacture())) {
            DetailFacture detail = toEntity(detailDto);
            if (detail != null) {
                detail.setFacture(entity);
                details.add(detail);
            }
        }
        entity.setDetailsFacture(details);
        return entity;
    }

    public static ReglementDto toDto(Reglement entity) {
        if (entity == null) return null;

        ReglementDto dto = new ReglementDto();
        dto.setIdReglement(entity.getIdReglement());
        dto.setMontantPaye(entity.getMontantPaye());
        dto.setMontantRestant(entity.getMontantRestant());
        dto.setPayee(entity.getPayee());
        dto.setDateReglement(entity.getDateReglement());
        dto.setFactureId(entity.getFacture() == null
                ? null : entity.getFacture().getIdFacture());
        return dto;
    }

    public static Reglement toEntity(ReglementDto dto) {
        if (dto == null) return null;

        Reglement entity = new Reglement();
        entity.setIdReglement(dto.getIdReglement());
        entity.setMontantPaye(dto.getMontantPaye());
        entity.setMontantRestant(dto.getMontantRestant());
        entity.setPayee(dto.getPayee());
        entity.setDateReglement(dto.getDateReglement());

        if (dto.getFactureId() != null) {
            Facture facture = new Facture();
            facture.setIdFacture(dto.getFactureId());
            entity.setFacture(facture);
        }

        return entity;
    }
}