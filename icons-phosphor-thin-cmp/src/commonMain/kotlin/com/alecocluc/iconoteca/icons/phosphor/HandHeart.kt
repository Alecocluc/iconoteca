package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.HandHeart: ImageVector
    get() {
        if (_HandHeart != null) {
            return _HandHeart!!
        }
        _HandHeart = ImageVector.Builder(
            name = "HandHeart",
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
                lineToRelative(-11.95f, 2.75f)
                curveTo(223.26f, 121.88f, 236f, 100.58f, 236f, 80f)
                curveToRelative(0f, -24.26f, -19.5f, -44f, -43.46f, -44f)
                arcTo(43.41f, 43.41f, 0f, false, false, 156f, 55.44f)
                arcTo(43.41f, 43.41f, 0f, false, false, 119.46f, 36f)
                curveTo(95.5f, 36f, 76f, 55.74f, 76f, 80f)
                curveToRelative(0f, 11.85f, 4.11f, 23.44f, 12.81f, 36f)
                arcToRelative(27.8f, 27.8f, 0f, false, false, -18.67f, 8.17f)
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
                moveTo(119.46f, 44f)
                arcTo(35.15f, 35.15f, 0f, false, true, 152.3f, 65.52f)
                arcToRelative(4f, 4f, 0f, false, false, 7.4f, 0f)
                arcTo(35.15f, 35.15f, 0f, false, true, 192.54f, 44f)
                curveTo(211.76f, 44f, 228f, 60.49f, 228f, 80f)
                curveToRelative(0f, 21.27f, -16.13f, 44f, -47.94f, 67.61f)
                lineTo(160.75f, 152f)
                arcTo(23.76f, 23.76f, 0f, false, false, 164f, 140f)
                arcToRelative(24f, 24f, 0f, false, false, -24f, -24f)
                horizontalLineTo(98.69f)
                curveTo(88.69f, 103f, 84f, 91.5f, 84f, 80f)
                curveTo(84f, 60.49f, 100.24f, 44f, 119.46f, 44f)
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
            }
        }.build()
        return _HandHeart!!
    }

@Suppress("ObjectPropertyName")
private var _HandHeart: ImageVector? = null
