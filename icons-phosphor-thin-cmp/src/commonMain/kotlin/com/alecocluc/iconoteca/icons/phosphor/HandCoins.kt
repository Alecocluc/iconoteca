package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.HandCoins: ImageVector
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
            ) {
                moveTo(227.9f, 144.24f)
                arcToRelative(20.45f, 20.45f, 0f, false, false, -17.84f, -3.53f)
                lineTo(160.75f, 152f)
                arcTo(23.76f, 23.76f, 0f, false, false, 164f, 140f)
                arcToRelative(24f, 24f, 0f, false, false, -24f, -24f)
                horizontalLineTo(89.94f)
                arcToRelative(27.81f, 27.81f, 0f, false, false, -19.8f, 8.2f)
                lineTo(46.34f, 148f)
                horizontalLineTo(16f)
                arcTo(12f, 12f, 0f, false, false, 4f, 160f)
                verticalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(120f)
                arcToRelative(4f, 4f, 0f, false, false, 1f, -0.12f)
                lineToRelative(64f, -16f)
                arcToRelative(4.69f, 4.69f, 0f, false, false, 0.6f, -0.2f)
                lineToRelative(38.82f, -16.54f)
                lineToRelative(0.22f, -0.1f)
                arcToRelative(20.6f, 20.6f, 0f, false, false, 3.29f, -34.8f)
                close()
                moveTo(12f, 200f)
                verticalLineTo(160f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(44f)
                verticalLineToRelative(48f)
                horizontalLineTo(16f)
                arcTo(4f, 4f, 0f, false, true, 12f, 200f)
                close()
                moveToRelative(209.13f, -28.17f)
                lineTo(182.72f, 188.2f)
                lineTo(119.51f, 204f)
                horizontalLineTo(52f)
                verticalLineTo(153.66f)
                lineToRelative(23.8f, -23.8f)
                arcTo(19.86f, 19.86f, 0f, false, true, 89.94f, 124f)
                horizontalLineTo(140f)
                arcToRelative(16f, 16f, 0f, false, true, 0f, 32f)
                horizontalLineTo(112f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(32f)
                arcToRelative(3.94f, 3.94f, 0f, false, false, 0.9f, -0.1f)
                lineToRelative(67f, -15.41f)
                lineToRelative(0.16f, 0f)
                arcToRelative(12.6f, 12.6f, 0f, false, true, 9f, 23.38f)
                close()
                moveTo(164f, 92f)
                arcToRelative(31.88f, 31.88f, 0f, false, false, 8.73f, -1.2f)
                arcToRelative(32f, 32f, 0f, true, false, 22.55f, -37.58f)
                arcTo(32f, 32f, 0f, true, false, 164f, 92f)
                close()
                moveToRelative(64f, -8f)
                arcToRelative(24f, 24f, 0f, true, true, -24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 228f, 84f)
                close()
                moveTo(164f, 36f)
                arcToRelative(24f, 24f, 0f, false, true, 23.74f, 20.46f)
                arcTo(32f, 32f, 0f, false, false, 172f, 82.62f)
                arcTo(24f, 24f, 0f, true, true, 164f, 36f)
                close()
            }
        }.build()
        return _HandCoins!!
    }

@Suppress("ObjectPropertyName")
private var _HandCoins: ImageVector? = null
