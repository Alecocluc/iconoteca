package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Pen20: ImageVector
    get() {
        if (_Pen20 != null) {
            return _Pen20!!
        }
        _Pen20 = ImageVector.Builder(
            name = "Pen20",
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
                curveToRelative(-0.33f, 0.32f, -0.56f, 0.74f, -0.66f, 1.2f)
                lineToRelative(-0.88f, 3.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.6f, 0.6f)
                lineToRelative(3.92f, -0.88f)
                curveToRelative(0.47f, -0.1f, 0.9f, -0.33f, 1.24f, -0.67f)
                lineToRelative(7.98f, -7.98f)
                lineToRelative(0.34f, 0.33f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.42f)
                lineToRelative(-0.94f, 0.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(0.94f, -0.94f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -2.82f)
                lineToRelative(-0.33f, -0.34f)
                lineToRelative(0.67f, -0.67f)
                arcToRelative(2.97f, 2.97f, 0f, false, false, 0.05f, -4.15f)
                close()
                moveToRelative(-3.55f, 0.65f)
                arcToRelative(1.97f, 1.97f, 0f, false, true, 2.79f, 2.8f)
                lineToRelative(-9.36f, 9.35f)
                curveToRelative(-0.2f, 0.2f, -0.46f, 0.35f, -0.74f, 0.4f)
                lineToRelative(-3.16f, 0.71f)
                lineToRelative(0.7f, -3.18f)
                curveToRelative(0.07f, -0.27f, 0.2f, -0.51f, 0.4f, -0.7f)
                lineToRelative(9.37f, -9.38f)
                close()
            }
        }.build()
        return _Pen20!!
    }

@Suppress("ObjectPropertyName")
private var _Pen20: ImageVector? = null
