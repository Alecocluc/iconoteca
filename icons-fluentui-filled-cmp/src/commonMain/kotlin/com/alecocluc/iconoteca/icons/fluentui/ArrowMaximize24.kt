package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowMaximize24: ImageVector
    get() {
        if (_ArrowMaximize24 != null) {
            return _ArrowMaximize24!!
        }
        _ArrowMaximize24 = ImageVector.Builder(
            name = "ArrowMaximize24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.5f, 3.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineTo(12f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(6.91f)
                lineTo(6.91f, 18.5f)
                horizontalLineTo(12f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(4.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(12f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(5.09f)
                lineTo(17.09f, 5.5f)
                horizontalLineTo(12f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(7.5f)
                close()
            }
        }.build()
        return _ArrowMaximize24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowMaximize24: ImageVector? = null
