
package com.ss.mobile.billing.service;

import com.ss.mobile.billing.model.SubmittedDocsTModal;
import com.ss.mobile.billing.repository.SubmittedDocsTRepository;
import java.util.Date;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SubmittedDocsTServiceImpl implements SubmittedDocsTService {
    @Autowired
    private SubmittedDocsTRepository submittedDocsTRepository;
    @PersistenceContext
    private EntityManager entityManager;

    public SubmittedDocsTModal save(SubmittedDocsTModal SubmittedDocsTModal) {
        SubmittedDocsTModal.setCreateDate(new Date());
        SubmittedDocsTModal.setRecordStatus(1);
        return (SubmittedDocsTModal)this.submittedDocsTRepository.save(SubmittedDocsTModal);
    }

    public SubmittedDocsTModal update(SubmittedDocsTModal SubmittedDocsTModal) {
        return (SubmittedDocsTModal)this.submittedDocsTRepository.save(SubmittedDocsTModal);
    }

    public List<SubmittedDocsTModal> findAll() {
        return this.submittedDocsTRepository.findAll();
    }

    @Transactional(
            readOnly = true
    )
    public List<SubmittedDocsTModal> findByWhere(String where) {
        try {
            Query query = null;
            if (where != null) {
                query = this.entityManager.createQuery("FROM SubmittedDocsTModal o WHERE " + where);
            }

            query.setMaxResults(1000);
            return query.getResultList();
        } catch (Exception ex) {
            throw ex;
        }
    }
}
