package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.HandbagSimple: ImageVector
    get() {
        if (_HandbagSimple != null) {
            return _HandbagSimple!!
        }
        _HandbagSimple = ImageVector.Builder(
            name = "HandbagSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(243.86f, 197.65f)
                lineToRelative(-14.25f, -120f)
                arcTo(20.06f, 20.06f, 0f, false, false, 209.67f, 60f)
                horizontalLineTo(179.83f)
                arcTo(52f, 52f, 0f, false, false, 76.17f, 60f)
                horizontalLineTo(46.33f)
                arcTo(20.06f, 20.06f, 0f, false, false, 26.39f, 77.65f)
                lineToRelative(-14.25f, 120f)
                arcTo(20f, 20f, 0f, false, false, 32.08f, 220f)
                horizontalLineTo(223.92f)
                arcToRelative(20f, 20f, 0f, false, false, 19.94f, -22.35f)
                close()
                moveTo(128f, 36f)
                arcToRelative(28f, 28f, 0f, false, true, 27.71f, 24f)
                horizontalLineTo(100.29f)
                arcTo(28f, 28f, 0f, false, true, 128f, 36f)
                close()
                moveTo(36.5f, 196f)
                lineTo(49.81f, 84f)
                horizontalLineTo(206.19f)
                lineTo(219.5f, 196f)
                close()
            }
        }.build()
        return _HandbagSimple!!
    }

@Suppress("ObjectPropertyName")
private var _HandbagSimple: ImageVector? = null
