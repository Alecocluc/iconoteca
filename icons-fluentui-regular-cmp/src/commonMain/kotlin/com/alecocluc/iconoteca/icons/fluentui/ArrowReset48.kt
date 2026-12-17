package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowReset48: ImageVector
    get() {
        if (_ArrowReset48 != null) {
            return _ArrowReset48!!
        }
        _ArrowReset48 = ImageVector.Builder(
            name = "ArrowReset48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.63f, 6.63f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, -1.76f)
                lineToRelative(-7.5f, 7.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 1.76f)
                lineToRelative(7.5f, 7.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, -1.76f)
                lineTo(8.27f, 14.5f)
                horizontalLineTo(26.5f)
                arcToRelative(13f, 13f, 0f, true, true, -13f, 13f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                arcTo(15.5f, 15.5f, 0f, true, false, 26.5f, 12f)
                horizontalLineTo(8.27f)
                lineToRelative(5.36f, -5.37f)
                close()
            }
        }.build()
        return _ArrowReset48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowReset48: ImageVector? = null
