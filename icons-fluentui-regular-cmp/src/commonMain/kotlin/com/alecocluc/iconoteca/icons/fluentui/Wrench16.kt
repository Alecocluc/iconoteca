package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Wrench16: ImageVector
    get() {
        if (_Wrench16 != null) {
            return _Wrench16!!
        }
        _Wrench16 = ImageVector.Builder(
            name = "Wrench16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 5f)
                arcToRelative(4f, 4f, 0f, false, true, 5.45f, -3.73f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.17f, 0.82f)
                lineTo(10.7f, 4f)
                lineTo(12f, 5.3f)
                lineToRelative(1.91f, -1.92f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.82f, 0.17f)
                arcToRelative(4f, 4f, 0f, false, true, -4.83f, 5.3f)
                lineToRelative(-5f, 5.07f)
                arcToRelative(1.99f, 1.99f, 0f, false, true, -2.85f, -2.77f)
                lineTo(7.1f, 5.9f)
                curveToRelative(-0.06f, -0.3f, -0.1f, -0.6f, -0.1f, -0.91f)
                close()
                moveToRelative(4f, -3f)
                arcToRelative(3f, 3f, 0f, false, false, -2.86f, 3.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.12f, 0.5f)
                lineToRelative(-5.25f, 5.44f)
                arcToRelative(0.99f, 0.99f, 0f, false, false, 1.41f, 1.38f)
                lineToRelative(5.23f, -5.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.53f, -0.11f)
                arcToRelative(3f, 3f, 0f, false, false, 4.05f, -3.09f)
                lineToRelative(-1.64f, 1.63f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineTo(11.28f, 2f)
                lineTo(11f, 2f)
                close()
            }
        }.build()
        return _Wrench16!!
    }

@Suppress("ObjectPropertyName")
private var _Wrench16: ImageVector? = null
