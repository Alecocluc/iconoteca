package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PlayCircle48: ImageVector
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
                moveTo(24f, 44f)
                arcToRelative(20f, 20f, 0f, true, false, 0f, -40f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, 40f)
                close()
                moveToRelative(9.77f, -21.29f)
                curveToRelative(0.97f, 0.58f, 0.97f, 2f, 0f, 2.58f)
                lineTo(21.4f, 32.68f)
                curveToRelative(-1.5f, 0.9f, -3.4f, -0.19f, -3.4f, -1.94f)
                verticalLineTo(17.26f)
                curveToRelative(0f, -1.75f, 1.9f, -2.83f, 3.4f, -1.93f)
                lineToRelative(12.37f, 7.38f)
                close()
            }
        }.build()
        return _PlayCircle48!!
    }

@Suppress("ObjectPropertyName")
private var _PlayCircle48: ImageVector? = null
