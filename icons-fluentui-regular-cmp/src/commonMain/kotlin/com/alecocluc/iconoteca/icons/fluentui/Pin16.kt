package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Pin16: ImageVector
    get() {
        if (_Pin16 != null) {
            return _Pin16!!
        }
        _Pin16 = ImageVector.Builder(
            name = "Pin16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.06f, 2.45f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.39f, 0.35f)
                lineTo(5.65f, 6.59f)
                lineToRelative(-2.8f, 0.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.2f, 0.82f)
                lineToRelative(2.14f, 2.15f)
                lineToRelative(-2.64f, 2.65f)
                lineTo(2f, 14f)
                lineToRelative(0.85f, -0.15f)
                lineToRelative(2.65f, -2.64f)
                lineToRelative(2.15f, 2.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.82f, -0.2f)
                lineToRelative(0.94f, -2.8f)
                lineToRelative(3.78f, -2.03f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0.35f, -2.38f)
                lineToRelative(-3.48f, -3.5f)
                close()
                moveToRelative(-1.5f, 0.82f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.8f, -0.12f)
                lineToRelative(3.48f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.12f, 0.8f)
                lineToRelative(-3.96f, 2.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.23f, 0.3f)
                lineToRelative(-0.75f, 2.22f)
                lineToRelative(-3.85f, -3.85f)
                lineToRelative(2.23f, -0.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.28f, -0.23f)
                lineToRelative(2.12f, -3.97f)
                close()
            }
        }.build()
        return _Pin16!!
    }

@Suppress("ObjectPropertyName")
private var _Pin16: ImageVector? = null
