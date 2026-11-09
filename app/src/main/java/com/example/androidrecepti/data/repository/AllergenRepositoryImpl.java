package com.example.androidrecepti.data.repository;
import com.example.androidrecepti.data.local.dao.AllergenDao;
import com.example.androidrecepti.data.local.entity.AllergenEntity;
import com.example.androidrecepti.domain.model.Allergen;
import com.example.androidrecepti.domain.repository.AllergenRepository;
import java.util.ArrayList;
import java.util.List;

public class AllergenRepositoryImpl implements AllergenRepository {

    private final AllergenDao allergenDao;

    public AllergenRepositoryImpl(AllergenDao allergenDao) {
        this.allergenDao = allergenDao;
    }

    @Override
    public void insert(Allergen allergen) {
        allergenDao.insert(convertToEntity(allergen));
    }

    @Override
    public void update(Allergen allergen) {
        allergenDao.update(convertToEntity(allergen));
    }

    @Override
    public void delete(Allergen allergen) {
        allergenDao.delete(convertToEntity(allergen));
    }

    @Override
    public Allergen getById(String id) {
        AllergenEntity entity = allergenDao.getById(id);

        if (entity == null) {
            return null;
        }

        return convertToModel(entity);
    }

    @Override
    public List<Allergen> getAll() {
        List<AllergenEntity> entities = allergenDao.getAll();
        List<Allergen> allergens = new ArrayList<>();

        for (AllergenEntity entity : entities) {
            allergens.add(convertToModel(entity));
        }

        return allergens;
    }

    private AllergenEntity convertToEntity(Allergen allergen) {
        AllergenEntity entity = new AllergenEntity();

        entity.setId(allergen.getId());
        entity.setName(allergen.getName());
        entity.setDescription(allergen.getDescription());

        return entity;
    }

    private Allergen convertToModel(AllergenEntity entity) {
        Allergen allergen = new Allergen();

        allergen.setId(entity.getId());
        allergen.setName(entity.getName());
        allergen.setDescription(entity.getDescription());

        return allergen;
    }
}