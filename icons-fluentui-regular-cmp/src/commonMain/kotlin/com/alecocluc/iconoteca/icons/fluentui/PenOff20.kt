package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PenOff20: ImageVector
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
                curveToRelative(-0.33f, 0.32f, -0.56f, 0.74f, -0.66f, 1.2f)
                lineToRelative(-0.88f, 3.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.6f, 0.6f)
                lineToRelative(3.92f, -0.88f)
                curveToRelative(0.47f, -0.1f, 0.9f, -0.33f, 1.24f, -0.67f)
                lineToRelative(3.98f, -3.98f)
                lineToRelative(5.4f, 5.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.71f)
                lineToRelative(-15f, -15f)
                close()
                moveToRelative(8.2f, 9.6f)
                lineToRelative(-3.99f, 3.98f)
                curveToRelative(-0.2f, 0.2f, -0.46f, 0.35f, -0.74f, 0.4f)
                lineToRelative(-3.16f, 0.71f)
                lineToRelative(0.7f, -3.18f)
                curveToRelative(0.07f, -0.27f, 0.2f, -0.51f, 0.4f, -0.7f)
                lineToRelative(3.99f, -4f)
                lineToRelative(2.8f, 2.79f)
                close()
                moveToRelative(5.37f, -5.38f)
                lineToRelative(-3.96f, 3.97f)
                lineToRelative(0.7f, 0.7f)
                lineToRelative(2.59f, -2.58f)
                lineToRelative(0.34f, 0.33f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.42f)
                lineToRelative(-0.94f, 0.94f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(0.94f, -0.94f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -2.82f)
                lineToRelative(-0.33f, -0.34f)
                lineToRelative(0.67f, -0.67f)
                arcToRelative(2.97f, 2.97f, 0f, false, false, -4.21f, -4.2f)
                lineTo(8.96f, 6.83f)
                lineToRelative(0.7f, 0.7f)
                lineToRelative(3.97f, -3.96f)
                arcToRelative(1.97f, 1.97f, 0f, false, true, 2.79f, 2.8f)
                close()
            }
        }.build()
        return _PenOff20!!
    }

@Suppress("ObjectPropertyName")
private var _PenOff20: ImageVector? = null
