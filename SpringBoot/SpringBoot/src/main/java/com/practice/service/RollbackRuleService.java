package com.practice.service;

import com.practice.exception.CustomCheckedException;
import com.practice.exception.CustomRuntimeException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RollbackRuleService {

    // Case 1: Mặc định rollback nếu RuntimeException
    @Transactional
    public void defaultRuntimeRollback() {
        System.out.println("Running defaultRuntimeRollback");
        throw new CustomRuntimeException("Gây rollback vì là RuntimeException");
    }

    // Case 2: Mặc định KHÔNG rollback nếu là checked exception
    @Transactional
    public void defaultCheckedNoRollback() throws CustomCheckedException {
        System.out.println("Running defaultCheckedNoRollback");
        throw new CustomCheckedException("Không rollback vì là checked exception");
    }

    // Case 3: Rollback cả checked exception (dùng rollbackFor)
    @Transactional(rollbackFor = CustomCheckedException.class)
    public void forceRollbackOnChecked() throws CustomCheckedException {
        System.out.println("Running forceRollbackOnChecked");
        throw new CustomCheckedException("Rollback vì đã cấu hình rollbackFor");
    }

    // Case 4: KHÔNG rollback cho RuntimeException (dùng noRollbackFor)
    @Transactional(noRollbackFor = CustomRuntimeException.class)
    public void preventRollbackOnRuntime() {
        System.out.println("Running preventRollbackOnRuntime");
        throw new CustomRuntimeException("Không rollback vì đã cấu hình noRollbackFor");
    }
}
