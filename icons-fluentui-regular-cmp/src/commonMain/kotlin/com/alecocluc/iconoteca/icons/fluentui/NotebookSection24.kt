package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NotebookSection24: ImageVector
    get() {
        if (_NotebookSection24 != null) {
            return _NotebookSection24!!
        }
        _NotebookSection24 = ImageVector.Builder(
            name = "NotebookSection24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.65f, 2f)
                horizontalLineToRelative(0.1f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                lineToRelative(0.01f, 0.1f)
                verticalLineToRelative(18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.1f)
                verticalLineTo(20f)
                horizontalLineTo(9.25f)
                curveTo(8.01f, 20f, 7f, 18.99f, 7f, 17.75f)
                verticalLineTo(6.25f)
                curveTo(7f, 5.01f, 8f, 4f, 9.25f, 4f)
                horizontalLineTo(15f)
                verticalLineTo(2.75f)
                curveToRelative(0f, -0.38f, 0.28f, -0.7f, 0.65f, -0.74f)
                lineToRelative(0.1f, -0.01f)
                horizontalLineToRelative(-0.1f)
                close()
                moveTo(15f, 5.5f)
                horizontalLineTo(9.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineTo(15f)
                verticalLineToRelative(-13f)
                close()
            }
        }.build()
        return _NotebookSection24!!
    }

@Suppress("ObjectPropertyName")
private var _NotebookSection24: ImageVector? = null
