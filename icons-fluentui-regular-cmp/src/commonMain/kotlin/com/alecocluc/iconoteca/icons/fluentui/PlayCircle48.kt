package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PlayCircle48: ImageVector
    get() {
        if (_PlayCircle48 != null) {
            return _PlayCircle48!!
        }
        _PlayCircle48 = ImageVector.Builder(
            name = "PlayCircle48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(33.77f, 22.71f)
                lineTo(21.4f, 15.33f)
                curveToRelative(-1.5f, -0.9f, -3.4f, 0.18f, -3.4f, 1.93f)
                verticalLineToRelative(13.48f)
                curveToRelative(0f, 1.75f, 1.9f, 2.83f, 3.4f, 1.94f)
                lineToRelative(12.37f, -7.4f)
                curveToRelative(0.97f, -0.57f, 0.97f, -1.99f, 0f, -2.57f)
                close()
                moveTo(24f, 44f)
                arcToRelative(20f, 20f, 0f, true, false, 0f, -40f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, 40f)
                close()
                moveToRelative(0f, -37.5f)
                arcToRelative(17.5f, 17.5f, 0f, true, true, 0f, 35f)
                arcToRelative(17.5f, 17.5f, 0f, false, true, 0f, -35f)
                close()
            }
        }.build()
        return _PlayCircle48!!
    }

@Suppress("ObjectPropertyName")
private var _PlayCircle48: ImageVector? = null
