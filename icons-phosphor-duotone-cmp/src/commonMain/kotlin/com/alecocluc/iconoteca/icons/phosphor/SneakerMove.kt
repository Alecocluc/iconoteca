package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.SneakerMove: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(248f, 192f)
                verticalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(147.31f)
                arcToRelative(8f, 8f, 0f, false, true, -5.65f, -2.34f)
                lineToRelative(-107.32f, -104f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.32f)
                lineToRelative(64f, -64.13f)
                arcToRelative(8f, 8f, 0f, false, true, 11.17f, 0.13f)
                lineToRelative(8.23f, 8.23f)
                arcToRelative(8f, 8f, 0f, false, true, 2.32f, 5.28f)
                curveToRelative(1.36f, 27.59f, 21.35f, 45.66f, 48.66f, 47.86f)
                arcToRelative(8f, 8f, 0f, false, true, 7.27f, 8f)
                verticalLineTo(120f)
                arcToRelative(40f, 40f, 0f, false, false, 40f, 40f)
                horizontalLineToRelative(0f)
                arcTo(32f, 32f, 0f, false, true, 248f, 192f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 152f)
                arcToRelative(32f, 32f, 0f, false, true, -32f, -32f)
                verticalLineTo(95.7f)
                arcToRelative(16f, 16f, 0f, false, false, -14.63f, -15.94f)
                curveToRelative(-24.35f, -2f, -40.18f, -17.39f, -41.31f, -40.27f)
                horizontalLineToRelative(0f)
                arcTo(16f, 16f, 0f, false, false, 123.4f, 29f)
                lineToRelative(-8.22f, -8.23f)
                arcToRelative(15.91f, 15.91f, 0f, false, false, -22.35f, -0.27f)
                lineToRelative(-0.15f, 0.14f)
                lineToRelative(-64f, 64.12f)
                arcToRelative(16f, 16f, 0f, false, false, 0f, 22.62f)
                lineToRelative(0.09f, 0.09f)
                lineToRelative(107.27f, 104f)
                arcTo(15.93f, 15.93f, 0f, false, false, 147.31f, 216f)
                horizontalLineTo(240f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineToRelative(-8f)
                arcTo(40f, 40f, 0f, false, false, 216f, 152f)
                close()
                moveToRelative(24f, 48f)
                horizontalLineTo(147.31f)
                lineToRelative(-0.09f, -0.08f)
                lineTo(40f, 96f)
                lineToRelative(63.87f, -64f)
                lineToRelative(8.21f, 8.2f)
                verticalLineToRelative(0f)
                curveToRelative(0.76f, 15.42f, 6.65f, 28.85f, 17f, 38.83f)
                curveToRelative(10f, 9.6f, 23.45f, 15.34f, 38.88f, 16.6f)
                verticalLineTo(112f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                horizontalLineToRelative(16.68f)
                arcToRelative(47.64f, 47.64f, 0f, false, false, 5.78f, 16f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(29.51f)
                arcTo(47.67f, 47.67f, 0f, false, false, 216f, 168f)
                arcToRelative(24f, 24f, 0f, false, true, 24f, 24f)
                close()
                moveTo(64f, 184f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
                moveToRelative(40f, 24f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(96f)
                arcTo(8f, 8f, 0f, false, true, 104f, 208f)
                close()
            }
        }.build()
        return _SneakerMove!!
    }

@Suppress("ObjectPropertyName")
private var _SneakerMove: ImageVector? = null
