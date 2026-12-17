package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowMaximize48: ImageVector
    get() {
        if (_ArrowMaximize48 != null) {
            return _ArrowMaximize48!!
        }
        _ArrowMaximize48 = ImageVector.Builder(
            name = "ArrowMaximize48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(39f, 7.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(15.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                verticalLineTo(12.62f)
                lineTo(12.62f, 37.5f)
                horizontalLineTo(24.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineTo(9f)
                arcTo(1.5f, 1.5f, 0f, false, true, 7.5f, 39f)
                verticalLineTo(23.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                verticalLineToRelative(11.88f)
                lineTo(35.38f, 10.5f)
                horizontalLineTo(23.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                horizontalLineTo(39f)
                close()
            }
        }.build()
        return _ArrowMaximize48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowMaximize48: ImageVector? = null
