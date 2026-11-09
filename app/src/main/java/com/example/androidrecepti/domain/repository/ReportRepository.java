package com.example.androidrecepti.domain.repository;
import com.example.androidrecepti.domain.model.Report;
import com.example.androidrecepti.domain.model.ReportStatus;
import com.example.androidrecepti.domain.model.ReportTargetType;
import java.util.List;

public interface ReportRepository {

    void insert(Report report);

    void update(Report report);

    void delete(Report report);

    Report getById(String id);

    List<Report> getAll();

    List<Report> getByUserId(String userId);

    List<Report> getByStatus(ReportStatus status);

    List<Report> getByTarget(ReportTargetType targetType, String targetId);
}