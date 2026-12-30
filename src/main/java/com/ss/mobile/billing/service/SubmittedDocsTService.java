//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.ss.mobile.billing.service;

import com.ss.mobile.billing.model.SubmittedDocsTModal;
import java.util.List;

public interface SubmittedDocsTService {
    SubmittedDocsTModal save(SubmittedDocsTModal submittedDocsTModal);

    SubmittedDocsTModal update(SubmittedDocsTModal submittedDocsTModal);

    List<SubmittedDocsTModal> findAll();

    List<SubmittedDocsTModal> findByWhere(String where);
}
