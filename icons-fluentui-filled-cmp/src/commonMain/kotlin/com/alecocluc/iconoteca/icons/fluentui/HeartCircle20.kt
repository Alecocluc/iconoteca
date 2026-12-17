package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HeartCircle20: ImageVector
    get() {
        if (_HeartCircle20 != null) {
            return _HeartCircle20!!
        }
        _HeartCircle20 = ImageVector.Builder(
            name = "HeartCircle20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 10f)
                arcToRelative(8f, 8f, 0f, true, false, 16f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                close()
                moveToRelative(7.6f, -2.39f)
                lineToRelative(0.39f, 0.4f)
                lineToRelative(0.4f, -0.4f)
                arcToRelative(2.12f, 2.12f, 0f, false, true, 3.03f, 2.96f)
                lineToRelative(-3.05f, 3.27f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.74f, 0f)
                lineToRelative(-3.06f, -3.28f)
                arcTo(2.11f, 2.11f, 0f, false, true, 9.6f, 7.61f)
                close()
            }
        }.build()
        return _HeartCircle20!!
    }

@Suppress("ObjectPropertyName")
private var _HeartCircle20: ImageVector? = null
