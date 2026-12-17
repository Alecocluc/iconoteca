package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Fan: ImageVector
    get() {
        if (_Fan != null) {
            return _Fan!!
        }
        _Fan = ImageVector.Builder(
            name = "Fan",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(231.06f, 135.52f)
                arcToRelative(58f, 58f, 0f, false, false, -88f, -33.42f)
                curveToRelative(-0.69f, -0.41f, -1.41f, -0.8f, -2.14f, -1.15f)
                lineToRelative(16.86f, -67.32f)
                arcToRelative(6f, 6f, 0f, false, false, -2.58f, -6.51f)
                arcTo(58f, 58f, 0f, true, false, 98f, 127.86f)
                verticalLineTo(128f)
                curveToRelative(0f, 0.77f, 0f, 1.54f, 0.1f, 2.3f)
                lineTo(31.37f, 149.36f)
                arcTo(6f, 6f, 0f, false, false, 27f, 154.85f)
                arcTo(58f, 58f, 0f, true, false, 142.88f, 154f)
                curveToRelative(0.7f, -0.4f, 1.39f, -0.83f, 2.06f, -1.29f)
                lineTo(194.81f, 201f)
                arcToRelative(6f, 6f, 0f, false, false, 6.94f, 1f)
                arcToRelative(58f, 58f, 0f, false, false, 29.31f, -66.51f)
                close()
                moveTo(110f, 128f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, 18f)
                arcTo(18f, 18f, 0f, false, true, 110f, 128f)
                close()
                moveTo(78f, 76f)
                arcToRelative(46f, 46f, 0f, false, true, 67.08f, -40.9f)
                lineTo(129.32f, 98f)
                quadToRelative(-0.66f, 0f, -1.32f, 0f)
                arcToRelative(30f, 30f, 0f, false, false, -27.33f, 17.66f)
                arcTo(45.84f, 45.84f, 0f, false, true, 78f, 76f)
                close()
                moveToRelative(30f, 121.3f)
                arcToRelative(46f, 46f, 0f, false, true, -69f, -37.64f)
                lineToRelative(62.39f, -17.82f)
                arcTo(30f, 30f, 0f, false, false, 128f, 158f)
                arcToRelative(29.29f, 29.29f, 0f, false, false, 3f, -0.15f)
                arcTo(45.85f, 45.85f, 0f, false, true, 108f, 197.3f)
                close()
                moveToRelative(106.9f, -23.76f)
                arcToRelative(45.91f, 45.91f, 0f, false, true, -15f, 15.7f)
                lineToRelative(-46.63f, -45.12f)
                arcToRelative(29.91f, 29.91f, 0f, false, false, -0.93f, -33.62f)
                arcToRelative(46f, 46f, 0f, false, true, 62.52f, 63f)
                close()
            }
        }.build()
        return _Fan!!
    }

@Suppress("ObjectPropertyName")
private var _Fan: ImageVector? = null
