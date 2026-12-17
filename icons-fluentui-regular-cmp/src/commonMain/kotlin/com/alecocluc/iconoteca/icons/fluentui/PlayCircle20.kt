package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PlayCircle20: ImageVector
    get() {
        if (_PlayCircle20 != null) {
            return _PlayCircle20!!
        }
        _PlayCircle20 = ImageVector.Builder(
            name = "PlayCircle20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.13f, 7.18f)
                arcTo(0.75f, 0.75f, 0f, false, false, 8f, 7.83f)
                verticalLineToRelative(4.34f)
                curveToRelative(0f, 0.57f, 0.63f, 0.94f, 1.13f, 0.65f)
                lineToRelative(4.12f, -2.39f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.86f)
                lineTo(9.13f, 7.18f)
                close()
                moveTo(2f, 10f)
                arcToRelative(8f, 8f, 0f, true, true, 16f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveToRelative(8f, -7f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, 14f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, -14f)
                close()
            }
        }.build()
        return _PlayCircle20!!
    }

@Suppress("ObjectPropertyName")
private var _PlayCircle20: ImageVector? = null
