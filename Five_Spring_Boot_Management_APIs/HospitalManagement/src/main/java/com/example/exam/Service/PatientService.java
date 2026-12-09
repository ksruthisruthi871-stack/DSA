package com.example.exam.Service;
import java.util.List;
import org.springframework.stereotype.Service;
import com.example.exam.Dao.PatientDao;
import com.example.exam.Model.PatientEntity;

@Service
public class PatientService {
    private final PatientDao dao;
    public PatientService(PatientDao dao) { this.dao = dao; }
    private PatientEntity require(Long id) {
        PatientEntity item = dao.getId(id);
        if (item == null) throw new java.util.NoSuchElementException("PatientEntity not found with id: " + id);
        return item;
    }
    public PatientEntity add(PatientEntity item) {

        return dao.add(item);
    }
    public List<PatientEntity> getAll() { return dao.getAll(); }
    public PatientEntity getById(Long id) { return require(id); }
    public PatientEntity update(Long id, PatientEntity item) {
        PatientEntity old = require(id);

        item.setPatientId(id);
        return dao.save(item);
    }
    public void delete(Long id) { require(id); dao.delete(id); }
    public List<PatientEntity> byDoctor(String d) { return dao.byDoctor(d); }
public List<PatientEntity> byDisease(String d) { return dao.byDisease(d); }
public List<PatientEntity> aboveAge() { return dao.aboveAge(60); }

}
