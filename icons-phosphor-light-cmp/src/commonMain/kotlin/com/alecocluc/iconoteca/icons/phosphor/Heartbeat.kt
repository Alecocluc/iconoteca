package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Heartbeat: ImageVector
    get() {
        if (_Heartbeat != null) {
            return _Heartbeat!!
        }
        _Heartbeat = ImageVector.Builder(
            name = "Heartbeat",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(72f, 134f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(68.79f)
                lineTo(83f, 100.67f)
                arcToRelative(6f, 6f, 0f, false, true, 10f, 0f)
                lineToRelative(27f, 40.51f)
                lineToRelative(11f, -16.51f)
                arcToRelative(6f, 6f, 0f, false, true, 5f, -2.67f)
                horizontalLineToRelative(24f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(139.21f)
                lineTo(125f, 155.33f)
                arcToRelative(6f, 6f, 0f, false, true, -10f, 0f)
                lineTo(88f, 114.82f)
                lineTo(77f, 131.33f)
                arcTo(6f, 6f, 0f, false, true, 72f, 134f)
                close()
                moveTo(178f, 34f)
                curveToRelative(-21f, 0f, -39.26f, 9.47f, -50f, 25.34f)
                curveTo(117.26f, 43.47f, 99f, 34f, 78f, 34f)
                arcTo(60.07f, 60.07f, 0f, false, false, 18f, 94f)
                quadToRelative(0f, 1.09f, 0f, 2.19f)
                arcToRelative(6f, 6f, 0f, true, false, 12f, -0.38f)
                curveToRelative(0f, -0.6f, 0f, -1.21f, 0f, -1.81f)
                arcTo(48.05f, 48.05f, 0f, false, true, 78f, 46f)
                curveToRelative(20.28f, 0f, 37.31f, 10.83f, 44.45f, 28.27f)
                arcToRelative(6f, 6f, 0f, false, false, 11.1f, 0f)
                curveTo(140.69f, 56.83f, 157.72f, 46f, 178f, 46f)
                arcToRelative(48.05f, 48.05f, 0f, false, true, 48f, 48f)
                curveToRelative(0f, 55.73f, -81.61f, 105.65f, -98f, 115.11f)
                curveToRelative(-9.84f, -5.66f, -43.09f, -25.82f, -68.16f, -53.16f)
                arcToRelative(6f, 6f, 0f, true, false, -8.84f, 8.1f)
                curveToRelative(30.94f, 33.77f, 72.41f, 56.29f, 74.16f, 57.23f)
                arcToRelative(6f, 6f, 0f, false, false, 5.68f, 0f)
                arcToRelative(334.68f, 334.68f, 0f, false, false, 53.06f, -37f)
                curveTo(219.8f, 153.59f, 238f, 123.2f, 238f, 94f)
                arcTo(60.07f, 60.07f, 0f, false, false, 178f, 34f)
                close()
            }
        }.build()
        return _Heartbeat!!
    }

@Suppress("ObjectPropertyName")
private var _Heartbeat: ImageVector? = null
