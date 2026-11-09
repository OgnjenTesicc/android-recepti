package com.example.androidrecepti.domain.repository;
import com.example.androidrecepti.domain.model.CategoryProposal;
import com.example.androidrecepti.domain.model.ProposalStatus;
import java.util.List;

public interface CategoryProposalRepository {

    void insert(CategoryProposal proposal);

    void update(CategoryProposal proposal);

    void delete(CategoryProposal proposal);

    CategoryProposal getById(String id);

    List<CategoryProposal> getAll();

    List<CategoryProposal> getByUserId(String userId);

    List<CategoryProposal> getByStatus(ProposalStatus status);
}