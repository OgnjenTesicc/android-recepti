package com.example.androidrecepti.data.repository;
import com.example.androidrecepti.data.local.dao.ReportDao;
import com.example.androidrecepti.data.local.entity.ReportEntity;
import com.example.androidrecepti.domain.model.Report;
import com.example.androidrecepti.domain.model.ReportStatus;
import com.example.androidrecepti.domain.model.ReportTargetType;
import com.example.androidrecepti.domain.repository.ReportRepository;
import java.util.ArrayList;
import java.util.List;

public class ReportRepositoryImpl implements ReportRepository {

    private final ReportDao reportDao;

    public ReportRepositoryImpl(ReportDao reportDao) {
        this.reportDao = reportDao;
    }

    @Override
    public void insert(Report report) {
        reportDao.insert(convertToEntity(report));
    }

    @Override
    public void update(Report report) {
        reportDao.update(convertToEntity(report));
    }

    @Override
    public void delete(Report report) {
        reportDao.delete(convertToEntity(report));
    }

    @Override
    public Report getById(String id) {
        ReportEntity entity = reportDao.getById(id);

        if (entity == null) {
            return null;
        }

        return convertToModel(entity);
    }

    @Override
    public List<Report> getAll() {
        List<ReportEntity> entities = reportDao.getAll();
        List<Report> reports = new ArrayList<>();

        for (ReportEntity entity : entities) {
            reports.add(convertToModel(entity));
        }

        return reports;
    }

    @Override
    public List<Report> getByUserId(String userId) {
        List<ReportEntity> entities = reportDao.getByUserId(userId);
        List<Report> reports = new ArrayList<>();

        for (ReportEntity entity : entities) {
            reports.add(convertToModel(entity));
        }

        return reports;
    }

    @Override
    public List<Report> getByStatus(ReportStatus status) {
        List<ReportEntity> entities = reportDao.getByStatus(status.name());
        List<Report> reports = new ArrayList<>();

        for (ReportEntity entity : entities) {
            reports.add(convertToModel(entity));
        }

        return reports;
    }

    @Override
    public List<Report> getByTarget(ReportTargetType targetType, String targetId) {
        List<ReportEntity> entities =
                reportDao.getByTarget(targetType.name(), targetId);

        List<Report> reports = new ArrayList<>();

        for (ReportEntity entity : entities) {
            reports.add(convertToModel(entity));
        }

        return reports;
    }

    private ReportEntity convertToEntity(Report report) {
        ReportEntity entity = new ReportEntity();

        entity.setId(report.getId());
        entity.setReporterUserId(report.getReporterUserId());
        entity.setTargetType(report.getTargetType().name());
        entity.setTargetId(report.getTargetId());
        entity.setRecipeId(report.getRecipeId());
        entity.setReason(report.getReason());
        entity.setStatus(report.getStatus().name());
        entity.setAdminReason(report.getAdminReason());
        entity.setCreatedAt(report.getCreatedAt());
        entity.setUpdatedAt(report.getUpdatedAt());

        return entity;
    }

    private Report convertToModel(ReportEntity entity) {
        Report report = new Report();

        report.setId(entity.getId());
        report.setReporterUserId(entity.getReporterUserId());
        report.setTargetType(ReportTargetType.valueOf(entity.getTargetType()));
        report.setTargetId(entity.getTargetId());
        report.setRecipeId(entity.getRecipeId());
        report.setReason(entity.getReason());
        report.setStatus(ReportStatus.valueOf(entity.getStatus()));
        report.setAdminReason(entity.getAdminReason());
        report.setCreatedAt(entity.getCreatedAt());
        report.setUpdatedAt(entity.getUpdatedAt());

        return report;
    }
}