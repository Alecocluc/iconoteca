package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PenOff20: ImageVector
    get() {
        if (_PenOff20 != null) {
            return _PenOff20!!
        }
        _PenOff20 = ImageVector.Builder(
            name = "PenOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(5.4f, 5.4f)
                lineToRelative(-4f, 4f)
                curveToRelative(-0.33f, 0.33f, -0.56f, 0.74f, -0.66f, 1.2f)
                lineToRelative(-0.88f, 3.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.6f, 0.6f)
                lineToRelative(3.92f, -0.87f)
                curveToRelative(0.47f, -0.1f, 0.9f, -0.34f, 1.24f, -0.68f)
                lineToRelative(3.98f, -3.98f)
                lineToRelative(5.4f, 5.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.71f)
                lineToRelative(-15f, -15f)
                close()
                moveToRelative(12.9f, 6.3f)
                lineToRelative(-2.59f, 2.6f)
                lineToRelative(-4.2f, -4.21f)
                lineToRelative(3.96f, -3.97f)
                arcToRelative(2.97f, 2.97f, 0f, false, true, 4.2f, 4.21f)
                lineToRelative(-0.66f, 0.67f)
                lineToRelative(0.33f, 0.34f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 2.82f)
                lineToRelative(-0.94f, 0.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(0.94f, -0.94f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.42f)
                lineToRelative(-0.34f, -0.33f)
                close()
            }
        }.build()
        return _PenOff20!!
    }

@Suppress("ObjectPropertyName")
private var _PenOff20: ImageVector? = null
