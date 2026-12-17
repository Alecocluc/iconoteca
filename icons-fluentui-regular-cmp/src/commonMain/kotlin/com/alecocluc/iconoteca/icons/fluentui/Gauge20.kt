package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Gauge20: ImageVector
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
                moveTo(12.47f, 5.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.65f, 0.28f)
                arcToRelative(5f, 5f, 0f, false, false, -5.36f, 8.2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                arcToRelative(6f, 6f, 0f, false, true, 6.42f, -9.83f)
                curveToRelative(0.26f, 0.1f, 0.39f, 0.39f, 0.29f, 0.65f)
                close()
                moveToRelative(2.47f, 2.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.65f, 0.29f)
                arcToRelative(6f, 6f, 0f, false, true, -1.35f, 6.42f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                arcToRelative(5f, 5f, 0f, false, false, 1.12f, -5.36f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.28f, -0.65f)
                close()
                moveToRelative(-0.85f, -1.71f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.64f, -0.01f)
                lineToRelative(-0.18f, 0.14f)
                arcTo(335.17f, 335.17f, 0f, false, false, 9.3f, 9.2f)
                curveToRelative(-0.14f, 0.12f, -0.27f, 0.24f, -0.34f, 0.33f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 2.28f, 1.95f)
                lineToRelative(0.27f, -0.4f)
                lineToRelative(0.38f, -0.62f)
                arcToRelative(123.47f, 123.47f, 0f, false, false, 2.2f, -3.82f)
                lineToRelative(0.12f, -0.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.11f, -0.62f)
                close()
                moveTo(10f, 18f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, -16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(7f, 7f, 0f, true, true, 0f, -14f)
                arcToRelative(7f, 7f, 0f, false, true, 0f, 14f)
                close()
            }
        }.build()
        return _Gauge20!!
    }

@Suppress("ObjectPropertyName")
private var _Gauge20: ImageVector? = null
