package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Person: ImageVector
    get() {
        if (_Person != null) {
            return _Person!!
        }
        _Person = ImageVector.Builder(
            name = "Person",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 70f)
                arcTo(30f, 30f, 0f, true, false, 98f, 40f)
                arcTo(30f, 30f, 0f, false, false, 128f, 70f)
                close()
                moveToRelative(0f, -48f)
                arcToRelative(18f, 18f, 0f, true, true, -18f, 18f)
                arcTo(18f, 18f, 0f, false, true, 128f, 22f)
                close()
                moveToRelative(88.88f, 113.42f)
                lineTo(171.67f, 84.16f)
                arcTo(30f, 30f, 0f, false, false, 149.17f, 74f)
                horizontalLineTo(106.83f)
                arcToRelative(30f, 30f, 0f, false, false, -22.5f, 10.15f)
                lineTo(39.12f, 135.42f)
                arcTo(18f, 18f, 0f, false, false, 64.46f, 161f)
                lineToRelative(21.11f, -16.93f)
                lineTo(67.44f, 212.92f)
                arcToRelative(18f, 18f, 0f, false, false, 32.75f, 14.94f)
                lineTo(128f, 180f)
                lineToRelative(27.81f, 47.91f)
                arcToRelative(18f, 18f, 0f, false, false, 32.75f, -14.94f)
                lineToRelative(-18.13f, -68.87f)
                lineTo(191.54f, 161f)
                arcToRelative(18f, 18f, 0f, false, false, 25.34f, -25.56f)
                close()
                moveToRelative(-8.63f, 16.82f)
                arcToRelative(6f, 6f, 0f, false, true, -8.49f, 0f)
                arcToRelative(4.15f, 4.15f, 0f, false, false, -0.49f, -0.44f)
                lineToRelative(-35.51f, -28.48f)
                arcToRelative(6f, 6f, 0f, false, false, -9.56f, 6.2f)
                lineToRelative(22.87f, 86.93f)
                arcToRelative(7.66f, 7.66f, 0f, false, false, 0.37f, 1f)
                arcToRelative(6f, 6f, 0f, false, true, -10.88f, 5.07f)
                arcToRelative(4.37f, 4.37f, 0f, false, false, -0.25f, -0.48f)
                lineTo(133.19f, 165f)
                arcToRelative(6f, 6f, 0f, false, false, -10.38f, 0f)
                lineTo(89.69f, 222.05f)
                arcToRelative(4.37f, 4.37f, 0f, false, false, -0.25f, 0.48f)
                arcToRelative(6f, 6f, 0f, false, true, -10.88f, -5.07f)
                arcToRelative(7.66f, 7.66f, 0f, false, false, 0.37f, -1f)
                lineToRelative(22.87f, -86.93f)
                arcTo(6f, 6f, 0f, false, false, 99.27f, 123f)
                arcTo(6.07f, 6.07f, 0f, false, false, 96f, 122f)
                arcToRelative(6f, 6f, 0f, false, false, -3.76f, 1.32f)
                lineTo(56.73f, 151.8f)
                arcToRelative(4.15f, 4.15f, 0f, false, false, -0.49f, 0.44f)
                arcToRelative(6f, 6f, 0f, false, true, -8.49f, -8.49f)
                lineToRelative(0.26f, -0.27f)
                lineTo(93.33f, 92.09f)
                arcTo(18f, 18f, 0f, false, true, 106.83f, 86f)
                horizontalLineToRelative(42.34f)
                arcToRelative(18f, 18f, 0f, false, true, 13.5f, 6.09f)
                lineTo(208f, 143.48f)
                lineToRelative(0.26f, 0.27f)
                arcTo(6f, 6f, 0f, false, true, 208.25f, 152.24f)
                close()
            }
        }.build()
        return _Person!!
    }

@Suppress("ObjectPropertyName")
private var _Person: ImageVector? = null
