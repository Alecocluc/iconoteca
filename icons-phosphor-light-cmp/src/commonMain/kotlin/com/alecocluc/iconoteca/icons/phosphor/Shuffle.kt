package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Shuffle: ImageVector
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
                moveTo(236.24f, 179.76f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 8.48f)
                lineToRelative(-24f, 24f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineTo(217.52f, 190f)
                horizontalLineTo(200.94f)
                arcToRelative(70.16f, 70.16f, 0f, false, true, -57f, -29.31f)
                lineToRelative(-41.71f, -58.4f)
                arcTo(58.11f, 58.11f, 0f, false, false, 55.06f, 78f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(55.06f)
                arcToRelative(70.16f, 70.16f, 0f, false, true, 57f, 29.31f)
                lineToRelative(41.71f, 58.4f)
                arcTo(58.11f, 58.11f, 0f, false, false, 200.94f, 178f)
                horizontalLineToRelative(16.58f)
                lineToRelative(-13.76f, -13.76f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                close()
                moveToRelative(-92.06f, -74.41f)
                arcToRelative(5.91f, 5.91f, 0f, false, false, 3.48f, 1.12f)
                arcToRelative(6f, 6f, 0f, false, false, 4.89f, -2.51f)
                lineToRelative(1.19f, -1.67f)
                arcTo(58.11f, 58.11f, 0f, false, true, 200.94f, 78f)
                horizontalLineToRelative(16.58f)
                lineTo(203.76f, 91.76f)
                arcToRelative(6f, 6f, 0f, true, false, 8.48f, 8.48f)
                lineToRelative(24f, -24f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -8.48f)
                lineToRelative(-24f, -24f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 8.48f)
                lineTo(217.52f, 66f)
                horizontalLineTo(200.94f)
                arcToRelative(70.16f, 70.16f, 0f, false, false, -57f, 29.31f)
                lineTo(142.78f, 97f)
                arcTo(6f, 6f, 0f, false, false, 144.18f, 105.35f)
                close()
                moveToRelative(-32.36f, 45.3f)
                arcToRelative(6f, 6f, 0f, false, false, -8.37f, 1.39f)
                lineToRelative(-1.19f, 1.67f)
                arcTo(58.11f, 58.11f, 0f, false, true, 55.06f, 178f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(55.06f)
                arcToRelative(70.16f, 70.16f, 0f, false, false, 57f, -29.31f)
                lineToRelative(1.19f, -1.67f)
                arcTo(6f, 6f, 0f, false, false, 111.82f, 150.65f)
                close()
            }
        }.build()
        return _Shuffle!!
    }

@Suppress("ObjectPropertyName")
private var _Shuffle: ImageVector? = null
