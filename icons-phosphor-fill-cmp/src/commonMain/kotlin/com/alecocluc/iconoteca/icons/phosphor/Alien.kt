package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Alien: ImageVector
    get() {
        if (_Alien != null) {
            return _Alien!!
        }
        _Alien = ImageVector.Builder(
            name = "Alien",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 16f)
                arcToRelative(96.11f, 96.11f, 0f, false, false, -96f, 96f)
                curveToRelative(0f, 24f, 12.56f, 55.06f, 33.61f, 83f)
                curveToRelative(21.18f, 28.15f, 44.5f, 45f, 62.39f, 45f)
                reflectiveCurveToRelative(41.21f, -16.81f, 62.39f, -45f)
                curveToRelative(21.05f, -28f, 33.61f, -59f, 33.61f, -83f)
                arcTo(96.11f, 96.11f, 0f, false, false, 128f, 16f)
                close()
                moveTo(64f, 116f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                arcToRelative(36f, 36f, 0f, false, true, 36f, 36f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                arcTo(36f, 36f, 0f, false, true, 64f, 116f)
                close()
                moveToRelative(80f, 84f)
                horizontalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
                moveToRelative(12f, -48f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                arcToRelative(36f, 36f, 0f, false, true, 36f, -36f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                arcTo(36f, 36f, 0f, false, true, 156f, 152f)
                close()
            }
        }.build()
        return _Alien!!
    }

@Suppress("ObjectPropertyName")
private var _Alien: ImageVector? = null
