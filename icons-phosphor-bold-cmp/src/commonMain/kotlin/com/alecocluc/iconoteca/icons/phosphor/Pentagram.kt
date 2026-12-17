package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Pentagram: ImageVector
    get() {
        if (_Pentagram != null) {
            return _Pentagram!!
        }
        _Pentagram = ImageVector.Builder(
            name = "Pentagram",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(243f, 89.83f)
                arcTo(19.94f, 19.94f, 0f, false, false, 224f, 76f)
                horizontalLineTo(165.85f)
                lineToRelative(-18.8f, -57.95f)
                arcTo(19.93f, 19.93f, 0f, false, false, 109f, 18f)
                lineTo(90.15f, 76f)
                horizontalLineTo(32f)
                arcTo(20f, 20f, 0f, false, false, 20.3f, 112.22f)
                lineToRelative(47.1f, 33.89f)
                lineToRelative(-18.07f, 55.7f)
                arcTo(20f, 20f, 0f, false, false, 80.07f, 224.2f)
                lineTo(128f, 189.71f)
                lineToRelative(47.89f, 34.45f)
                arcToRelative(20f, 20f, 0f, false, false, 30.78f, -22.35f)
                lineToRelative(-18.07f, -55.7f)
                lineToRelative(47.15f, -33.92f)
                arcTo(20f, 20f, 0f, false, false, 243f, 89.83f)
                close()
                moveTo(128f, 37.11f)
                lineTo(140.62f, 76f)
                horizontalLineTo(115.38f)
                close()
                moveTo(44.42f, 100f)
                horizontalLineTo(82.36f)
                lineToRelative(-7.18f, 22.13f)
                close()
                moveToRelative(31.51f, 97.6f)
                lineToRelative(11.93f, -36.78f)
                lineToRelative(19.59f, 14.1f)
                close()
                moveToRelative(19.71f, -60.75f)
                lineToRelative(12f, -36.85f)
                horizontalLineToRelative(40.82f)
                lineToRelative(12f, 36.85f)
                lineTo(128f, 160.14f)
                close()
                moveToRelative(52.91f, 38.07f)
                lineToRelative(19.59f, -14.1f)
                lineToRelative(11.93f, 36.78f)
                close()
                moveToRelative(32.27f, -52.79f)
                lineTo(173.64f, 100f)
                horizontalLineToRelative(37.94f)
                close()
            }
        }.build()
        return _Pentagram!!
    }

@Suppress("ObjectPropertyName")
private var _Pentagram: ImageVector? = null
