package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowDownLeft48: ImageVector
    get() {
        if (_ArrowDownLeft48 != null) {
            return _ArrowDownLeft48!!
        }
        _ArrowDownLeft48 = ImageVector.Builder(
            name = "ArrowDownLeft48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25.5f, 42f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineTo(11.12f)
                lineTo(41.56f, 8.56f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.12f, -2.12f)
                lineTo(9f, 36.88f)
                verticalLineTo(22.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                verticalLineToRelative(18f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(18f)
                close()
            }
        }.build()
        return _ArrowDownLeft48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownLeft48: ImageVector? = null
