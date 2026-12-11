package com.dahyun.cal_ledger_api.entity;

import com.dahyun.cal_ledger_api.constant.YnCode;
import com.dahyun.cal_ledger_api.entity.common.BaseAuditEntity;
import jakarta.persistence.*;
import lombok.*;
/**
 * packageName    : com.dahyun.cal_ledger_api.entity
 * fileName       : File
 * author         : note
 * date           : 2026-12-11
 * description    :
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2026-12-11        note       최초 생성
 */
@Entity
@Table(name = "file")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class File extends BaseAuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "file_nm", nullable = false, length = 255)
    private String fileNm;

    @Column(name = "org_file_nm", nullable = false, length = 255)
    private String orgFileNm;

    @Column(name = "file_path", nullable = false, length = 500)
    private String filePath;

    @Column(name = "file_size", nullable = false)
    private Long fileSize;

    @Column(name = "extension", length = 20)
    private String extension;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(name = "use_at", nullable = false, length = 1)
    private YnCode useAt = YnCode.Y;
}