package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Shuffle: ImageVector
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
                moveTo(234.83f, 181.17f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 5.66f)
                lineToRelative(-24f, 24f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineTo(222.34f, 188f)
                horizontalLineToRelative(-21.4f)
                arcToRelative(68.15f, 68.15f, 0f, false, true, -55.34f, -28.48f)
                lineToRelative(-41.71f, -58.39f)
                arcTo(60.11f, 60.11f, 0f, false, false, 55.06f, 76f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(55.06f)
                arcTo(68.15f, 68.15f, 0f, false, true, 110.4f, 96.48f)
                lineToRelative(41.71f, 58.39f)
                arcTo(60.11f, 60.11f, 0f, false, false, 200.94f, 180f)
                horizontalLineToRelative(21.4f)
                lineToRelative(-17.17f, -17.17f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                close()
                moveToRelative(-89.49f, -77.44f)
                arcToRelative(4f, 4f, 0f, false, false, 5.58f, -0.93f)
                lineToRelative(1.19f, -1.67f)
                arcTo(60.11f, 60.11f, 0f, false, true, 200.94f, 76f)
                horizontalLineToRelative(21.4f)
                lineTo(205.17f, 93.17f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 5.66f)
                lineToRelative(24f, -24f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -5.66f)
                lineToRelative(-24f, -24f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 5.66f)
                lineTo(222.34f, 68f)
                horizontalLineToRelative(-21.4f)
                arcTo(68.15f, 68.15f, 0f, false, false, 145.6f, 96.48f)
                lineToRelative(-1.19f, 1.67f)
                arcTo(4f, 4f, 0f, false, false, 145.34f, 103.73f)
                close()
                moveToRelative(-34.68f, 48.54f)
                arcToRelative(4f, 4f, 0f, false, false, -5.58f, 0.93f)
                lineToRelative(-1.19f, 1.67f)
                arcTo(60.11f, 60.11f, 0f, false, true, 55.06f, 180f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(55.06f)
                arcToRelative(68.15f, 68.15f, 0f, false, false, 55.34f, -28.48f)
                lineToRelative(1.19f, -1.67f)
                arcTo(4f, 4f, 0f, false, false, 110.66f, 152.27f)
                close()
            }
        }.build()
        return _Shuffle!!
    }

@Suppress("ObjectPropertyName")
private var _Shuffle: ImageVector? = null
