package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Pin12: ImageVector
    get() {
        if (_Pin12 != null) {
            return _Pin12!!
        }
        _Pin12 = ImageVector.Builder(
            name = "Pin12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.05f, 1.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.38f, 0.34f)
                lineTo(4.14f, 4.61f)
                lineToRelative(-2.33f, 0.93f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.16f, 0.81f)
                lineTo(3.29f, 8f)
                lineToRelative(-2.14f, 2.15f)
                lineTo(1f, 11f)
                lineToRelative(0.85f, -0.15f)
                lineTo(4f, 8.71f)
                lineToRelative(1.65f, 1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.81f, -0.16f)
                lineToRelative(0.94f, -2.34f)
                lineToRelative(2.82f, -1.52f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0.34f, -2.38f)
                lineToRelative(-2.5f, -2.51f)
                close()
                moveToRelative(-1.5f, 0.82f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.8f, -0.12f)
                lineToRelative(2.5f, 2.52f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.1f, 0.79f)
                lineTo(6.75f, 7.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.22f, 0.25f)
                lineToRelative(-0.72f, 1.8f)
                lineToRelative(-2.93f, -2.93f)
                lineToRelative(1.8f, -0.71f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.25f, -0.23f)
                lineToRelative(1.61f, -2.98f)
                close()
            }
        }.build()
        return _Pin12!!
    }

@Suppress("ObjectPropertyName")
private var _Pin12: ImageVector? = null
