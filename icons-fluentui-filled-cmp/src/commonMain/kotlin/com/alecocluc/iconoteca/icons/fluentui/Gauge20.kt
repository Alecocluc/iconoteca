package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Gauge20: ImageVector
    get() {
        if (_Gauge20 != null) {
            return _Gauge20!!
        }
        _Gauge20 = ImageVector.Builder(
            name = "Gauge20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 18f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, -16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
                moveToRelative(1.82f, -12.66f)
                arcToRelative(5f, 5f, 0f, false, false, -5.36f, 8.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                arcToRelative(6f, 6f, 0f, false, true, 6.42f, -9.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.36f, 0.93f)
                close()
                moveToRelative(3.77f, 2.48f)
                arcToRelative(6f, 6f, 0f, false, true, -1.35f, 6.42f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                arcToRelative(5f, 5f, 0f, false, false, 1.12f, -5.36f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.93f, -0.36f)
                close()
                moveToRelative(-1.5f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.1f, 0.62f)
                lineToRelative(-0.1f, 0.2f)
                arcToRelative(323.59f, 323.59f, 0f, false, true, -0.69f, 1.2f)
                lineToRelative(-0.23f, 0.4f)
                lineToRelative(-0.3f, 0.53f)
                arcToRelative(184.46f, 184.46f, 0f, false, true, -1.48f, 2.48f)
                arcToRelative(4.28f, 4.28f, 0f, false, true, -0.16f, 0.23f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -2.28f, -1.95f)
                curveToRelative(0.07f, -0.09f, 0.2f, -0.2f, 0.34f, -0.33f)
                lineToRelative(0.56f, -0.48f)
                arcToRelative(125.12f, 125.12f, 0f, false, true, 2.96f, -2.4f)
                lineToRelative(0.27f, -0.22f)
                lineToRelative(0.37f, -0.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.64f, 0.02f)
                close()
            }
        }.build()
        return _Gauge20!!
    }

@Suppress("ObjectPropertyName")
private var _Gauge20: ImageVector? = null
