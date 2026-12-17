package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Gauge16: ImageVector
    get() {
        if (_Gauge16 != null) {
            return _Gauge16!!
        }
        _Gauge16 = ImageVector.Builder(
            name = "Gauge16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1f)
                arcToRelative(7f, 7f, 0f, true, true, 0f, 14f)
                arcTo(7f, 7f, 0f, false, true, 8f, 1f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(5f, 5f, 0f, false, false, -3.14f, 8.89f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.63f, -0.78f)
                arcToRelative(4f, 4f, 0f, false, true, 2.96f, -7.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.1f, -0.99f)
                arcTo(5.05f, 5.05f, 0f, false, false, 8f, 3f)
                close()
                moveToRelative(4.42f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.44f, 0.55f)
                lineTo(12f, 8f)
                arcToRelative(4f, 4f, 0f, false, true, -1.49f, 3.11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.63f, 0.78f)
                arcToRelative(5f, 5f, 0f, false, false, 1.83f, -4.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.55f, -0.45f)
                close()
                moveToRelative(-1.29f, -2.48f)
                curveToRelative(-0.33f, -0.1f, -0.63f, 0.22f, -0.92f, 0.41f)
                curveToRelative(-0.86f, 0.57f, -2.72f, 1.81f, -3.1f, 2.18f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.77f, 1.77f)
                curveToRelative(0.38f, -0.37f, 1.62f, -2.24f, 2.19f, -3.1f)
                curveToRelative(0.2f, -0.28f, 0.5f, -0.57f, 0.42f, -0.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.36f, -0.36f)
                close()
            }
        }.build()
        return _Gauge16!!
    }

@Suppress("ObjectPropertyName")
private var _Gauge16: ImageVector? = null
