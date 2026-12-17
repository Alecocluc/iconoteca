package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Cut20: ImageVector
    get() {
        if (_Cut20 != null) {
            return _Cut20!!
        }
        _Cut20 = ImageVector.Builder(
            name = "Cut20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(14.88f, 3.16f)
                lineToRelative(-3.1f, 4.77f)
                lineToRelative(-0.9f, -1.38f)
                lineToRelative(2.74f, -4.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.26f, 0.8f)
                close()
                moveToRelative(-2.38f, 8.6f)
                arcToRelative(3.24f, 3.24f, 0f, false, true, 4.5f, 2.99f)
                arcToRelative(3.25f, 3.25f, 0f, true, true, -5.72f, -2.11f)
                lineTo(10f, 10.66f)
                lineToRelative(-1.28f, 1.98f)
                arcToRelative(3.25f, 3.25f, 0f, true, true, -1.21f, -0.88f)
                lineToRelative(1.6f, -2.47f)
                lineToRelative(-3.99f, -6.13f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.26f, -0.82f)
                lineToRelative(6.12f, 9.41f)
                close()
                moveToRelative(0.2f, 1.6f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 0.01f, -0.02f)
                lineToRelative(-0.02f, 0.02f)
                close()
                moveTo(6.24f, 13f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 0f, 3.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0f, -3.5f)
                close()
            }
        }.build()
        return _Cut20!!
    }

@Suppress("ObjectPropertyName")
private var _Cut20: ImageVector? = null
