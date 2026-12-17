package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PenProhibited20: ImageVector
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
                moveTo(17.18f, 2.93f)
                arcToRelative(2.97f, 2.97f, 0f, false, false, -4.26f, -0.06f)
                lineToRelative(-9.37f, 9.38f)
                curveToRelative(-0.33f, 0.33f, -0.56f, 0.74f, -0.66f, 1.2f)
                lineToRelative(-0.88f, 3.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.6f, 0.6f)
                lineToRelative(3.92f, -0.87f)
                curveToRelative(0.47f, -0.1f, 0.9f, -0.34f, 1.24f, -0.68f)
                lineTo(8.2f, 16f)
                arcTo(5.5f, 5.5f, 0f, false, true, 15f, 9.2f)
                lineToRelative(2.13f, -2.12f)
                arcToRelative(2.97f, 2.97f, 0f, false, false, 0.05f, -4.15f)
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
