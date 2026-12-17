package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowReset48: ImageVector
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
                moveTo(13.81f, 6.81f)
                arcTo(1.5f, 1.5f, 0f, false, false, 11.7f, 4.7f)
                lineToRelative(-7.5f, 7.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 2.12f)
                lineToRelative(7.5f, 7.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.12f, -2.12f)
                lineToRelative(-4.94f, -4.94f)
                horizontalLineTo(26.5f)
                arcTo(12.75f, 12.75f, 0f, true, true, 13.75f, 27.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                arcTo(15.75f, 15.75f, 0f, true, false, 26.5f, 11.75f)
                horizontalLineTo(8.87f)
                lineToRelative(4.94f, -4.94f)
                close()
            }
        }.build()
        return _ArrowReset48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowReset48: ImageVector? = null
