package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Gauge16: ImageVector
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
                moveToRelative(0f, 1f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, 12f)
                arcTo(6f, 6f, 0f, false, false, 8f, 2f)
                close()
                moveToRelative(0f, 1f)
                curveToRelative(0.19f, 0f, 0.37f, 0.01f, 0.55f, 0.03f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.1f, 1f)
                lineTo(8f, 4f)
                arcToRelative(4f, 4f, 0f, false, false, -2.51f, 7.11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.63f, 0.78f)
                arcTo(5f, 5f, 0f, false, true, 8f, 3f)
                close()
                moveToRelative(4.42f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.55f, 0.45f)
                arcToRelative(5.04f, 5.04f, 0f, false, true, -1.83f, 4.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.63f, -0.78f)
                arcToRelative(4f, 4f, 0f, false, false, 1.47f, -3.56f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.44f, -0.55f)
                close()
                moveToRelative(-2.2f, -2.07f)
                curveToRelative(0.28f, -0.19f, 0.58f, -0.5f, 0.91f, -0.41f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.36f, 0.35f)
                curveToRelative(0.08f, 0.34f, -0.23f, 0.63f, -0.42f, 0.92f)
                curveToRelative(-0.57f, 0.85f, -1.81f, 2.72f, -2.19f, 3.1f)
                arcTo(1.25f, 1.25f, 0f, false, true, 7.12f, 7.1f)
                curveToRelative(0.37f, -0.37f, 2.23f, -1.61f, 3.1f, -2.18f)
                close()
            }
        }.build()
        return _Gauge16!!
    }

@Suppress("ObjectPropertyName")
private var _Gauge16: ImageVector? = null
