package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NotebookSubsection20: ImageVector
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
                moveTo(13.5f, 2f)
                horizontalLineToRelative(-0.07f)
                curveToRelative(-0.24f, 0.05f, -0.43f, 0.3f, -0.43f, 0.6f)
                verticalLineTo(4f)
                horizontalLineTo(7.5f)
                curveTo(6.67f, 4f, 6f, 4.67f, 6f, 5.5f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(13f)
                verticalLineTo(17.48f)
                curveToRelative(0.04f, 0.3f, 0.25f, 0.52f, 0.5f, 0.52f)
                curveToRelative(0.28f, 0f, 0.5f, -0.27f, 0.5f, -0.6f)
                verticalLineTo(2.52f)
                curveToRelative(-0.04f, -0.3f, -0.25f, -0.52f, -0.5f, -0.52f)
                close()
            }
        }.build()
        return _NotebookSubsection20!!
    }

@Suppress("ObjectPropertyName")
private var _NotebookSubsection20: ImageVector? = null
