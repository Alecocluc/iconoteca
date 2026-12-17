package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NotebookSubsection20: ImageVector
    get() {
        if (_NotebookSubsection20 != null) {
            return _NotebookSubsection20!!
        }
        _NotebookSubsection20 = ImageVector.Builder(
            name = "NotebookSubsection20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 5.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 7.5f, 2f)
                horizontalLineTo(10f)
                curveToRelative(0.82f, 0f, 1.54f, 0.4f, 2f, 1f)
                horizontalLineTo(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5f, 5.5f)
                verticalLineTo(15f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -1f, -2f)
                verticalLineTo(5.5f)
                close()
                moveTo(13.43f, 2f)
                horizontalLineToRelative(0.07f)
                curveToRelative(0.25f, 0f, 0.46f, 0.23f, 0.5f, 0.52f)
                verticalLineTo(17.4f)
                curveToRelative(0f, 0.33f, -0.22f, 0.6f, -0.5f, 0.6f)
                curveToRelative(-0.25f, 0f, -0.46f, -0.23f, -0.5f, -0.52f)
                verticalLineTo(17f)
                horizontalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(5f)
                verticalLineTo(2.6f)
                curveToRelative(0f, -0.3f, 0.19f, -0.55f, 0.43f, -0.6f)
                close()
                moveTo(8f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(5f)
                verticalLineTo(5f)
                horizontalLineTo(8f)
                close()
            }
        }.build()
        return _NotebookSubsection20!!
    }

@Suppress("ObjectPropertyName")
private var _NotebookSubsection20: ImageVector? = null
