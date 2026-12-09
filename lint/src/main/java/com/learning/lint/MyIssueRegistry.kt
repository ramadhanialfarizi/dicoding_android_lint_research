package com.learning.lint

import com.android.tools.lint.client.api.IssueRegistry
import com.android.tools.lint.detector.api.CURRENT_API
import com.android.tools.lint.detector.api.Issue

/*
this is the entry point (catalog) that registers
your custom lint rules with Android Lint.

Without it, Android Lint won't discover or run detectors like
*/
class MyIssueRegistry: IssueRegistry()  {
    override val issues: List<Issue>
        get() = listOf(NamingPatternDetector.ISSUE_NAMING_PATTERN)

    override val api = CURRENT_API
}