package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ShuffleAngular: ImageVector
    get() {
        if (_ShuffleAngular != null) {
            return _ShuffleAngular!!
        }
        _ShuffleAngular = ImageVector.Builder(
            name = "ShuffleAngular",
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
                horizontalLineTo(172.12f)
                arcToRelative(12f, 12f, 0f, false, true, -9.77f, -5f)
                lineTo(87.14f, 77.67f)
                arcTo(4f, 4f, 0f, false, false, 83.88f, 76f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(83.88f)
                arcToRelative(12f, 12f, 0f, false, true, 9.77f, 5f)
                lineToRelative(75.21f, 105.31f)
                arcToRelative(4f, 4f, 0f, false, false, 3.26f, 1.67f)
                horizontalLineToRelative(50.22f)
                lineToRelative(-17.17f, -17.17f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                close()
                moveToRelative(-89.49f, -77.44f)
                arcToRelative(4f, 4f, 0f, false, false, 5.58f, -0.93f)
                lineToRelative(17.94f, -25.13f)
                arcTo(4f, 4f, 0f, false, true, 172.12f, 76f)
                horizontalLineToRelative(50.22f)
                lineTo(205.17f, 93.17f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 5.66f)
                lineToRelative(24f, -24f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -5.66f)
                lineToRelative(-24f, -24f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 5.66f)
                lineTo(222.34f, 68f)
                horizontalLineTo(172.12f)
                arcToRelative(12f, 12f, 0f, false, false, -9.77f, 5f)
                lineTo(144.41f, 98.15f)
                arcTo(4f, 4f, 0f, false, false, 145.34f, 103.73f)
                close()
                moveToRelative(-34.68f, 48.54f)
                arcToRelative(4f, 4f, 0f, false, false, -5.58f, 0.93f)
                lineTo(87.14f, 178.33f)
                arcTo(4f, 4f, 0f, false, true, 83.88f, 180f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(83.88f)
                arcToRelative(12f, 12f, 0f, false, false, 9.77f, -5f)
                lineToRelative(17.94f, -25.13f)
                arcTo(4f, 4f, 0f, false, false, 110.66f, 152.27f)
                close()
            }
        }.build()
        return _ShuffleAngular!!
    }

@Suppress("ObjectPropertyName")
private var _ShuffleAngular: ImageVector? = null
