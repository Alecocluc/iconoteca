package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Bicycle: ImageVector
    get() {
        if (_Bicycle != null) {
            return _Bicycle!!
        }
        _Bicycle = ImageVector.Builder(
            name = "Bicycle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 114f)
                arcToRelative(45.88f, 45.88f, 0f, false, false, -17.8f, 3.58f)
                lineTo(162.45f, 70f)
                horizontalLineTo(192f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, 10f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                arcToRelative(22f, 22f, 0f, false, false, -22f, -22f)
                horizontalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, false, -5.18f, 9f)
                lineToRelative(13.4f, 23f)
                horizontalLineTo(98.11f)
                lineTo(81.18f, 61f)
                arcTo(6f, 6f, 0f, false, false, 76f, 58f)
                horizontalLineTo(48f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(72.55f)
                lineToRelative(15f, 25.64f)
                lineTo(70f, 119.62f)
                arcToRelative(46.22f, 46.22f, 0f, true, false, 9.68f, 7.09f)
                lineTo(94.11f, 107f)
                lineTo(126.82f, 163f)
                arcToRelative(6f, 6f, 0f, false, false, 5.19f, 3f)
                arcToRelative(5.91f, 5.91f, 0f, false, false, 3f, -0.82f)
                arcToRelative(6f, 6f, 0f, false, false, 2.16f, -8.2f)
                lineToRelative(-32.07f, -55f)
                horizontalLineToRelative(62.11f)
                lineToRelative(12.63f, 21.66f)
                arcTo(46f, 46f, 0f, true, false, 208f, 114f)
                close()
                moveTo(82f, 160f)
                arcToRelative(34f, 34f, 0f, true, true, -19.13f, -30.57f)
                lineToRelative(-19.72f, 27f)
                arcToRelative(6f, 6f, 0f, false, false, 9.7f, 7.08f)
                lineToRelative(19.7f, -27f)
                arcTo(33.88f, 33.88f, 0f, false, true, 82f, 160f)
                close()
                moveToRelative(126f, 34f)
                arcToRelative(34f, 34f, 0f, false, true, -22f, -59.86f)
                lineTo(202.82f, 163f)
                arcToRelative(6f, 6f, 0f, false, false, 5.19f, 3f)
                arcToRelative(5.91f, 5.91f, 0f, false, false, 3f, -0.82f)
                arcToRelative(6f, 6f, 0f, false, false, 2.16f, -8.2f)
                lineToRelative(-16.86f, -28.91f)
                arcTo(34f, 34f, 0f, true, true, 208f, 194f)
                close()
            }
        }.build()
        return _Bicycle!!
    }

@Suppress("ObjectPropertyName")
private var _Bicycle: ImageVector? = null
