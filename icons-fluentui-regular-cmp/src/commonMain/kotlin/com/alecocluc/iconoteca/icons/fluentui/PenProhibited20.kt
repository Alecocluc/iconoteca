package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PenProhibited20: ImageVector
    get() {
        if (_PenProhibited20 != null) {
            return _PenProhibited20!!
        }
        _PenProhibited20 = ImageVector.Builder(
            name = "PenProhibited20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.92f, 2.87f)
                arcToRelative(2.97f, 2.97f, 0f, false, true, 4.2f, 4.2f)
                lineTo(15f, 9.22f)
                curveToRelative(-0.39f, -0.11f, -0.8f, -0.18f, -1.21f, -0.2f)
                lineToRelative(2.63f, -2.64f)
                arcToRelative(1.97f, 1.97f, 0f, false, false, -2.8f, -2.8f)
                lineToRelative(-9.37f, 9.38f)
                curveToRelative(-0.2f, 0.2f, -0.32f, 0.44f, -0.38f, 0.7f)
                lineToRelative(-0.71f, 3.2f)
                lineToRelative(3.16f, -0.71f)
                curveToRelative(0.28f, -0.06f, 0.54f, -0.2f, 0.74f, -0.41f)
                lineToRelative(0.95f, -0.95f)
                curveToRelative(0.02f, 0.42f, 0.09f, 0.83f, 0.2f, 1.22f)
                lineToRelative(-0.44f, 0.44f)
                curveToRelative(-0.34f, 0.34f, -0.77f, 0.57f, -1.24f, 0.67f)
                lineTo(2.61f, 18f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.6f, -0.6f)
                lineToRelative(0.88f, -3.95f)
                curveToRelative(0.1f, -0.45f, 0.33f, -0.87f, 0.66f, -1.2f)
                lineToRelative(9.37f, -9.37f)
                close()
                moveTo(9f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -9f, 0f)
                close()
                moveToRelative(1f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 5.6f, -2.8f)
                lineToRelative(-4.9f, 4.9f)
                arcToRelative(3.48f, 3.48f, 0f, false, true, -0.7f, -2.1f)
                close()
                moveToRelative(3.5f, 3.5f)
                curveToRelative(-0.79f, 0f, -1.51f, -0.26f, -2.1f, -0.7f)
                lineToRelative(4.9f, -4.9f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -2.8f, 5.6f)
                close()
            }
        }.build()
        return _PenProhibited20!!
    }

@Suppress("ObjectPropertyName")
private var _PenProhibited20: ImageVector? = null
