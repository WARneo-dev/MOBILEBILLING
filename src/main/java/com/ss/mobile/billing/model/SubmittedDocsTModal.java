//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.ss.mobile.billing.model;

import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import lombok.Data;
import org.hibernate.annotations.Where;

@Data
@Entity
@Table(
        name = "SUBMITTED_DOCS_T"
)
@Where(
        clause = "RECORD_STATUS=1"
)
public class SubmittedDocsTModal {
    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "submitted_docs_seq_gen"
    )
    @SequenceGenerator(
            name = "submitted_docs_seq_gen",
            sequenceName = "SUBMITTED_DOCS_SEQ",
            schema = "MOBILE_BILLING",
            allocationSize = 1
    )
    private Long id;
    @Column(
            name = "CREATE_DATE"
    )
    private Date createDate;
    @Column(
            name = "UPDATE_DATE"
    )
    private Date updateDate;
    @Column(
            name = "RECORD_STATUS"
    )
    private Integer recordStatus = 1;
    @Column(
            name = "FILE_NAME"
    )
    private String fileName;
    @Column(
            name = "FILE_URL"
    )
    private String fileUrl;
    @Column(
            name = "MONTH_YEAR"
    )
    private String monthYear;
    @Column(
            name = "ACCOUNT_NO"
    )
    private String accountNo;
}
