package org.bsiri.gegerator.repositories;

import org.bsiri.gegerator.testinfra.SqlDatasetTestExecutionListener;
import org.springframework.boot.data.r2dbc.test.autoconfigure.DataR2dbcTest;
import org.springframework.test.context.TestExecutionListeners;

/*
 * Mother class for repository testing; so that all code
 * go into it.
 */
@DataR2dbcTest
@TestExecutionListeners(
        listeners = SqlDatasetTestExecutionListener.class,
        mergeMode = TestExecutionListeners.MergeMode.MERGE_WITH_DEFAULTS
)
public abstract class AbstractRepositoryTest {
}
