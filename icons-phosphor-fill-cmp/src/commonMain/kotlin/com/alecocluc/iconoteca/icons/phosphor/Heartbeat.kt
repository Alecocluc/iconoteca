package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Heartbeat: ImageVector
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
                moveTo(240f, 94f)
                curveToRelative(0f, 70f, -103.79f, 126.66f, -108.21f, 129f)
                arcToRelative(8f, 8f, 0f, false, true, -7.58f, 0f)
                curveToRelative(-3.35f, -1.8f, -63.55f, -34.69f, -92.68f, -80.89f)
                arcTo(4f, 4f, 0f, false, true, 34.92f, 136f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, 6.66f, -3.56f)
                lineToRelative(9.34f, -14f)
                lineToRelative(25.34f, 38f)
                arcToRelative(8f, 8f, 0f, false, false, 9.16f, 3.16f)
                arcToRelative(8.23f, 8.23f, 0f, false, false, 4.28f, -3.34f)
                lineTo(140.28f, 136f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8.53f)
                arcToRelative(8.18f, 8.18f, 0f, false, false, -8.25f, -7.47f)
                horizontalLineTo(136f)
                arcToRelative(8f, 8f, 0f, false, false, -6.66f, 3.56f)
                lineToRelative(-9.34f, 14f)
                lineToRelative(-25.34f, -38f)
                arcToRelative(8f, 8f, 0f, false, false, -9.17f, -3.16f)
                arcToRelative(8.25f, 8.25f, 0f, false, false, -4.27f, 3.34f)
                lineTo(67.72f, 120f)
                horizontalLineTo(23.53f)
                arcToRelative(4f, 4f, 0f, false, true, -3.83f, -2.81f)
                arcTo(76.93f, 76.93f, 0f, false, true, 16f, 94f)
                arcTo(62.07f, 62.07f, 0f, false, true, 78f, 32f)
                curveToRelative(20.65f, 0f, 38.73f, 8.88f, 50f, 23.89f)
                curveTo(139.27f, 40.88f, 157.35f, 32f, 178f, 32f)
                arcTo(62.07f, 62.07f, 0f, false, true, 240f, 94f)
                close()
            }
        }.build()
        return _Heartbeat!!
    }

@Suppress("ObjectPropertyName")
private var _Heartbeat: ImageVector? = null
