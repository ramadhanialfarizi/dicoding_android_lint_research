package com.learning.lint

import com.android.tools.lint.client.api.UElementHandler
import com.android.tools.lint.detector.api.Category
import com.android.tools.lint.detector.api.Detector
import com.android.tools.lint.detector.api.Implementation
import com.android.tools.lint.detector.api.Issue
import com.android.tools.lint.detector.api.JavaContext
import com.android.tools.lint.detector.api.Scope
import com.android.tools.lint.detector.api.Severity
import org.jetbrains.uast.UClass

/**
 * NamingPatternDetector is a custom Android Lint Detector
 * that checks whether class names in Java/Kotlin files
 * follow the CamelCase naming convention.
 */

@Suppress("UnstableApiUsage")
class NamingPatternDetector  : Detector(), Detector.UastScanner {

    /*
    UastScanner (Detector.UastScanner) is one of the scanner interfaces in a Lint Detector.
    UAST stands for Unified Abstract Syntax Tree, which allows analyzing
    both Kotlin and Java files at the same time.

    Besides UastScanner, other scanners you can use are:
    - XmlScanner: For XML files such as layouts and drawables.
    - ClassScanner: For compiled bytecode.
    - BinaryResourceScanner: For binary resources such as images.
    - ResourceFolderScanner: For resource folders such as values, drawable, xml, etc.
    - GradleScanner: For Gradle files such as build.gradle or settings.gradle.
    - OtherFileScanner: For ProGuard, text, YAML, and other files.
    */

    companion object {

        /*
        id: Unique identifier used for @SuppressLint warnings, etc.
        briefDescription: Short description shown in the IDE warning dialog.
        explanation: Full description of the issue and how to fix it; supports Markdown such as `monospace`, *italic*, and **bold**.
        category: Issue category type.
        priority: Priority level of the issue, ranging from 0 to 10.
        severity: Importance level of the issue: IGNORE, INFORMATIONAL, WARNING, ERROR, or FATAL.
        implementation: Specifies the Detector class and the scope of files to inspect.
        */
        val ISSUE_NAMING_PATTERN: Issue = Issue.create(
            id = "NamingPattern",
            briefDescription = "Class names should use CamelCase.",
            explanation = """
                  Write class names using CamelCase.
                  See valid examples at https://google.github.io/styleguide/javaguide.html#s5.3-camel-case
                   """,
            category = Category.CORRECTNESS,
            priority = 6,
            severity = Severity.WARNING,
            implementation = Implementation(
                NamingPatternDetector::class.java,
                Scope.JAVA_FILE_SCOPE
            )
        )
    }

    override fun getApplicableUastTypes() = listOf(UClass::class.java)

    override fun createUastHandler(context: JavaContext): UElementHandler {
        return object : UElementHandler() {
            override fun visitClass(node: UClass) {
                if (node.name?.isDefinedCamelCase() == false) {
                    context.report(
                        ISSUE_NAMING_PATTERN, node,
                        context.getNameLocation(node),
                        "Class names should use CamelCase."
                    )
                }
            }
        }
    }
}

private fun String.isDefinedCamelCase(): Boolean {
    val charArray = toCharArray()
    return charArray
        .mapIndexed { index, current ->
            current to charArray.getOrNull(index + 1)
        }
        .none {
            it.first.isUpperCase() && it.second?.isUpperCase() ?: false
        }
}