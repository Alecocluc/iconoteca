package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Shuffle: ImageVector
    get() {
        if (_Shuffle != null) {
            return _Shuffle!!
        }
        _Shuffle = ImageVector.Builder(
            name = "Shuffle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240.49f, 175.51f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 17f)
                lineToRelative(-24f, 24f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineTo(203f, 196f)
                horizontalLineToRelative(-2.09f)
                arcToRelative(76.17f, 76.17f, 0f, false, true, -61.85f, -31.83f)
                lineTo(97.38f, 105.78f)
                arcTo(52.1f, 52.1f, 0f, false, false, 55.06f, 84f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(55.06f)
                arcToRelative(76.17f, 76.17f, 0f, false, true, 61.85f, 31.83f)
                lineToRelative(41.71f, 58.39f)
                arcTo(52.1f, 52.1f, 0f, false, false, 200.94f, 172f)
                horizontalLineTo(203f)
                lineToRelative(-3.52f, -3.51f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                close()
                moveToRelative(-95.62f, -72.62f)
                arcToRelative(12f, 12f, 0f, false, false, 16.93f, -1.13f)
                arcTo(52f, 52f, 0f, false, true, 200.94f, 84f)
                horizontalLineTo(203f)
                lineToRelative(-3.52f, 3.51f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                lineToRelative(24f, -24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -17f)
                lineToRelative(-24f, -24f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 17f)
                lineTo(203f, 60f)
                horizontalLineToRelative(-2.09f)
                arcToRelative(76f, 76f, 0f, false, false, -57.2f, 26f)
                arcTo(12f, 12f, 0f, false, false, 144.87f, 102.89f)
                close()
                moveToRelative(-33.74f, 50.22f)
                arcToRelative(12f, 12f, 0f, false, false, -16.93f, 1.13f)
                arcTo(52f, 52f, 0f, false, true, 55.06f, 172f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(55.06f)
                arcToRelative(76f, 76f, 0f, false, false, 57.2f, -26f)
                arcTo(12f, 12f, 0f, false, false, 111.13f, 153.11f)
                close()
            }
        }.build()
        return _Shuffle!!
    }

@Suppress("ObjectPropertyName")
private var _Shuffle: ImageVector? = null
