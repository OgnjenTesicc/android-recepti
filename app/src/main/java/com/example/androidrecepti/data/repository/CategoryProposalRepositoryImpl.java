package com.example.androidrecepti.data.repository;
import com.example.androidrecepti.data.local.dao.CategoryProposalDao;
import com.example.androidrecepti.data.local.entity.CategoryProposalEntity;
import com.example.androidrecepti.domain.model.CategoryProposal;
import com.example.androidrecepti.domain.model.ProposalStatus;
import com.example.androidrecepti.domain.repository.CategoryProposalRepository;
import java.util.ArrayList;
import java.util.List;

public class CategoryProposalRepositoryImpl implements CategoryProposalRepository {

    private final CategoryProposalDao categoryProposalDao;

    public CategoryProposalRepositoryImpl(CategoryProposalDao categoryProposalDao) {
        this.categoryProposalDao = categoryProposalDao;
    }

    @Override
    public void insert(CategoryProposal proposal) {
        categoryProposalDao.insert(convertToEntity(proposal));
    }

    @Override
    public void update(CategoryProposal proposal) {
        categoryProposalDao.update(convertToEntity(proposal));
    }

    @Override
    public void delete(CategoryProposal proposal) {
        categoryProposalDao.delete(convertToEntity(proposal));
    }

    @Override
    public CategoryProposal getById(String id) {
        CategoryProposalEntity entity = categoryProposalDao.getById(id);

        if (entity == null) {
            return null;
        }

        return convertToModel(entity);
    }

    @Override
    public List<CategoryProposal> getAll() {
        List<CategoryProposalEntity> entities = categoryProposalDao.getAll();
        List<CategoryProposal> proposals = new ArrayList<>();

        for (CategoryProposalEntity entity : entities) {
            proposals.add(convertToModel(entity));
        }

        return proposals;
    }

    @Override
    public List<CategoryProposal> getByUserId(String userId) {
        List<CategoryProposalEntity> entities = categoryProposalDao.getByUserId(userId);
        List<CategoryProposal> proposals = new ArrayList<>();

        for (CategoryProposalEntity entity : entities) {
            proposals.add(convertToModel(entity));
        }

        return proposals;
    }

    @Override
    public List<CategoryProposal> getByStatus(ProposalStatus status) {
        List<CategoryProposalEntity> entities =
                categoryProposalDao.getByStatus(status.name());

        List<CategoryProposal> proposals = new ArrayList<>();

        for (CategoryProposalEntity entity : entities) {
            proposals.add(convertToModel(entity));
        }

        return proposals;
    }

    private CategoryProposalEntity convertToEntity(CategoryProposal proposal) {
        CategoryProposalEntity entity = new CategoryProposalEntity();

        entity.setId(proposal.getId());
        entity.setUserId(proposal.getUserId());
        entity.setTargetIngredientId(proposal.getTargetIngredientId());
        entity.setProposedName(proposal.getProposedName());
        entity.setExplanation(proposal.getExplanation());
        entity.setStatus(proposal.getStatus().name());
        entity.setAdminResponse(proposal.getAdminResponse());
        entity.setCreatedAt(proposal.getCreatedAt());
        entity.setUpdatedAt(proposal.getUpdatedAt());

        return entity;
    }

    private CategoryProposal convertToModel(CategoryProposalEntity entity) {
        CategoryProposal proposal = new CategoryProposal();

        proposal.setId(entity.getId());
        proposal.setUserId(entity.getUserId());
        proposal.setTargetIngredientId(entity.getTargetIngredientId());
        proposal.setProposedName(entity.getProposedName());
        proposal.setExplanation(entity.getExplanation());
        proposal.setStatus(ProposalStatus.valueOf(entity.getStatus()));
        proposal.setAdminResponse(entity.getAdminResponse());
        proposal.setCreatedAt(entity.getCreatedAt());
        proposal.setUpdatedAt(entity.getUpdatedAt());

        return proposal;
    }
}