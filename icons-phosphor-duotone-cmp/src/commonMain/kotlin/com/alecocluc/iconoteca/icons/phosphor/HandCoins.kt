package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.HandCoins: ImageVector
    get() {
        if (_HandCoins != null) {
            return _HandCoins!!
        }
        _HandCoins = ImageVector.Builder(
            name = "HandCoins",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(16f, 152f)
                horizontalLineTo(48f)
                verticalLineToRelative(56f)
                horizontalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(160f)
                arcTo(8f, 8f, 0f, false, true, 16f, 152f)
                close()
                moveTo(204f, 56f)
                arcToRelative(28f, 28f, 0f, false, false, -12f, 2.71f)
                horizontalLineToRelative(0f)
                arcTo(28f, 28f, 0f, true, false, 176f, 85.29f)
                horizontalLineToRelative(0f)
                arcTo(28f, 28f, 0f, true, false, 204f, 56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230.33f, 141.06f)
                arcToRelative(24.43f, 24.43f, 0f, false, false, -21.24f, -4.23f)
                lineToRelative(-41.84f, 9.62f)
                arcTo(28f, 28f, 0f, false, false, 140f, 112f)
                horizontalLineTo(89.94f)
                arcToRelative(31.82f, 31.82f, 0f, false, false, -22.63f, 9.37f)
                lineTo(44.69f, 144f)
                horizontalLineTo(16f)
                arcTo(16f, 16f, 0f, false, false, 0f, 160f)
                verticalLineToRelative(40f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(120f)
                arcToRelative(7.93f, 7.93f, 0f, false, false, 1.94f, -0.24f)
                lineToRelative(64f, -16f)
                arcToRelative(6.94f, 6.94f, 0f, false, false, 1.19f, -0.4f)
                lineTo(226f, 182.82f)
                lineToRelative(0.44f, -0.2f)
                arcToRelative(24.6f, 24.6f, 0f, false, false, 3.93f, -41.56f)
                close()
                moveTo(16f, 160f)
                horizontalLineTo(40f)
                verticalLineToRelative(40f)
                horizontalLineTo(16f)
                close()
                moveToRelative(203.43f, 8.21f)
                lineToRelative(-38f, 16.18f)
                lineTo(119f, 200f)
                horizontalLineTo(56f)
                verticalLineTo(155.31f)
                lineToRelative(22.63f, -22.62f)
                arcTo(15.86f, 15.86f, 0f, false, true, 89.94f, 128f)
                horizontalLineTo(140f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(32f)
                arcToRelative(8.32f, 8.32f, 0f, false, false, 1.79f, -0.2f)
                lineToRelative(67f, -15.41f)
                lineToRelative(0.31f, -0.08f)
                arcToRelative(8.6f, 8.6f, 0f, false, true, 6.3f, 15.9f)
                close()
                moveTo(164f, 96f)
                arcToRelative(36f, 36f, 0f, false, false, 5.9f, -0.48f)
                arcToRelative(36f, 36f, 0f, true, false, 28.22f, -47f)
                arcTo(36f, 36f, 0f, true, false, 164f, 96f)
                close()
                moveToRelative(60f, -12f)
                arcToRelative(20f, 20f, 0f, true, true, -20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 224f, 84f)
                close()
                moveTo(164f, 40f)
                arcToRelative(20f, 20f, 0f, false, true, 19.25f, 14.61f)
                arcToRelative(36f, 36f, 0f, false, false, -15f, 24.93f)
                arcTo(20.42f, 20.42f, 0f, false, true, 164f, 80f)
                arcToRelative(20f, 20f, 0f, false, true, 0f, -40f)
                close()
            }
        }.build()
        return _HandCoins!!
    }

@Suppress("ObjectPropertyName")
private var _HandCoins: ImageVector? = null
