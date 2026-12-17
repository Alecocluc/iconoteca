package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Palette: ImageVector
    get() {
        if (_Palette != null) {
            return _Palette!!
        }
        _Palette = ImageVector.Builder(
            name = "Palette",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(203.57f, 51f)
                arcTo(107.9f, 107.9f, 0f, false, false, 20f, 128f)
                curveToRelative(0f, 44.72f, 27.6f, 82.25f, 72f, 97.94f)
                arcTo(36f, 36f, 0f, false, false, 140f, 192f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(46.21f)
                arcToRelative(35.79f, 35.79f, 0f, false, false, 35.1f, -28f)
                arcTo(108.6f, 108.6f, 0f, false, false, 236f, 127.09f)
                arcTo(107.23f, 107.23f, 0f, false, false, 203.57f, 51f)
                close()
                moveToRelative(6.34f, 95.67f)
                arcToRelative(11.91f, 11.91f, 0f, false, true, -11.7f, 9.3f)
                horizontalLineTo(152f)
                arcToRelative(36f, 36f, 0f, false, false, -36f, 36f)
                arcToRelative(12f, 12f, 0f, false, true, -16f, 11.3f)
                curveToRelative(-16.65f, -5.88f, -30.65f, -15.76f, -40.48f, -28.56f)
                arcTo(76f, 76f, 0f, false, true, 44f, 128f)
                arcToRelative(84f, 84f, 0f, false, true, 83.13f, -84f)
                horizontalLineTo(128f)
                arcToRelative(84.35f, 84.35f, 0f, false, true, 84f, 83.29f)
                arcTo(84.72f, 84.72f, 0f, false, true, 209.91f, 146.71f)
                close()
                moveTo(144f, 76f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 144f, 76f)
                close()
                moveToRelative(-44f, 24f)
                arcTo(16f, 16f, 0f, true, true, 84f, 84f)
                arcTo(16f, 16f, 0f, false, true, 100f, 100f)
                close()
                moveToRelative(0f, 56f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 100f, 156f)
                close()
                moveToRelative(88f, -56f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 188f, 100f)
                close()
            }
        }.build()
        return _Palette!!
    }

@Suppress("ObjectPropertyName")
private var _Palette: ImageVector? = null
