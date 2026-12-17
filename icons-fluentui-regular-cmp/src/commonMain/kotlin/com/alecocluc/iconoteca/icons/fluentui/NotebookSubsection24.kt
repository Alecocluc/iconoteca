package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NotebookSubsection24: ImageVector
    get() {
        if (_NotebookSubsection24 != null) {
            return _NotebookSubsection24!!
        }
        _NotebookSubsection24 = ImageVector.Builder(
            name = "NotebookSubsection24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 2f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, 4.5f)
                verticalLineToRelative(9.4f)
                curveToRelative(0f, 0.98f, 0.63f, 1.81f, 1.5f, 2.12f)
                verticalLineTo(6.5f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(5f)
                arcTo(2.25f, 2.25f, 0f, false, false, 11.88f, 2f)
                horizontalLineTo(9f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 6.75f)
                curveTo(7f, 5.51f, 8f, 4.5f, 9.25f, 4.5f)
                horizontalLineTo(15f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(20f)
                horizontalLineTo(9.25f)
                curveTo(8.01f, 20f, 7f, 19f, 7f, 17.75f)
                verticalLineToRelative(-11f)
                close()
                moveToRelative(8f, 11.75f)
                verticalLineTo(6f)
                horizontalLineTo(9.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(11f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineTo(15f)
                close()
            }
        }.build()
        return _NotebookSubsection24!!
    }

@Suppress("ObjectPropertyName")
private var _NotebookSubsection24: ImageVector? = null
