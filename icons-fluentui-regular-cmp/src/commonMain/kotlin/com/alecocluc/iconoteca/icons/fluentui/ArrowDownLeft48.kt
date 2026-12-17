package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowDownLeft48: ImageVector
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
                moveTo(25.75f, 42f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(10.27f)
                lineTo(41.63f, 8.13f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, -1.76f)
                lineTo(8.5f, 37.73f)
                verticalLineTo(22.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.5f, 0f)
                verticalLineToRelative(18.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(18.5f)
                close()
            }
        }.build()
        return _ArrowDownLeft48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownLeft48: ImageVector? = null
