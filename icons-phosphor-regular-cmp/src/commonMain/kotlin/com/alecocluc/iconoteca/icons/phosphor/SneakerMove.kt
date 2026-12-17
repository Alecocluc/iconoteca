package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.SneakerMove: ImageVector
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
                moveTo(104f, 208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(96f)
                arcTo(8f, 8f, 0f, false, true, 104f, 208f)
                close()
                moveTo(72f, 176f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(64f)
                arcTo(8f, 8f, 0f, false, false, 72f, 176f)
                close()
                moveToRelative(184f, 16f)
                verticalLineToRelative(8f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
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
                curveToRelative(1.13f, 22.88f, 17f, 38.31f, 41.31f, 40.27f)
                arcTo(16f, 16f, 0f, false, true, 184f, 95.7f)
                verticalLineTo(120f)
                arcToRelative(32f, 32f, 0f, false, false, 32f, 32f)
                arcTo(40f, 40f, 0f, false, true, 256f, 192f)
                close()
                moveToRelative(-16f, 0f)
                arcToRelative(24f, 24f, 0f, false, false, -24f, -24f)
                arcToRelative(47.67f, 47.67f, 0f, false, true, -26.49f, -8f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(14.46f)
                arcToRelative(47.64f, 47.64f, 0f, false, true, -5.78f, -16f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, true, true, 0f, -16f)
                horizontalLineToRelative(16f)
                verticalLineTo(95.7f)
                curveToRelative(-15.43f, -1.26f, -28.88f, -7f, -38.88f, -16.6f)
                curveToRelative(-10.39f, -10f, -16.28f, -23.41f, -17f, -38.83f)
                verticalLineToRelative(0f)
                lineTo(103.87f, 32f)
                lineTo(40f, 96f)
                lineToRelative(107.22f, 103.9f)
                lineToRelative(0.09f, 0.08f)
                horizontalLineTo(240f)
                close()
            }
        }.build()
        return _SneakerMove!!
    }

@Suppress("ObjectPropertyName")
private var _SneakerMove: ImageVector? = null
