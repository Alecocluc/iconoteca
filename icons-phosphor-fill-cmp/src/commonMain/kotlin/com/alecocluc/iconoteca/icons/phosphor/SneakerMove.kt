package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.SneakerMove: ImageVector
    get() {
        if (_SneakerMove != null) {
            return _SneakerMove!!
        }
        _SneakerMove = ImageVector.Builder(
            name = "SneakerMove",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 200.41f)
                arcTo(15.91f, 15.91f, 0f, false, true, 240f, 216f)
                horizontalLineTo(147.31f)
                arcToRelative(15.93f, 15.93f, 0f, false, true, -11.26f, -4.63f)
                lineTo(28.78f, 107.42f)
                lineToRelative(-0.09f, -0.09f)
                arcToRelative(16f, 16f, 0f, false, true, 0f, -22.62f)
                lineToRelative(64f, -64.12f)
                lineToRelative(0.15f, -0.14f)
                arcToRelative(15.91f, 15.91f, 0f, false, true, 22.35f, 0.27f)
                lineTo(123.4f, 29f)
                arcToRelative(16f, 16f, 0f, false, true, 4.66f, 10.54f)
                horizontalLineToRelative(0f)
                curveToRelative(1.13f, 22.83f, 16.91f, 38.26f, 41.19f, 40.26f)
                arcTo(16.13f, 16.13f, 0f, false, true, 184f, 95.7f)
                verticalLineTo(108f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8.53f)
                arcToRelative(8.18f, 8.18f, 0f, false, false, 8.25f, 7.47f)
                horizontalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 3.55f)
                arcToRelative(31.31f, 31.31f, 0f, false, false, 1.64f, 7.14f)
                arcToRelative(4f, 4f, 0f, false, true, -3.77f, 5.3f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8.53f)
                arcToRelative(8.17f, 8.17f, 0f, false, false, 8.25f, 7.47f)
                horizontalLineTo(216f)
                arcTo(40f, 40f, 0f, false, true, 256f, 200.41f)
                close()
                moveTo(72f, 176f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(64f)
                arcTo(8f, 8f, 0f, false, false, 72f, 176f)
                close()
                moveToRelative(24f, 24f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
            }
        }.build()
        return _SneakerMove!!
    }

@Suppress("ObjectPropertyName")
private var _SneakerMove: ImageVector? = null
