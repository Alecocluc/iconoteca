package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Loopback: ImageVector
    get() {
        if (_Loopback != null) {
            return _Loopback!!
        }
        _Loopback = ImageVector.Builder(
            name = "Loopback",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(6.333f, 18.413f)
                lineToRelative(2.512f, -1.615f)
                lineToRelative(3.179f, 1.814f)
                lineToRelative(3.209f, -1.876f)
                lineToRelative(2.656f, 1.515f)
                lineToRelative(-5.849f, 3.418f)
                lineToRelative(-5.707f, -3.256f)
                close()
                moveTo(5.273f, 6.239f)
                lineToRelative(6.687f, -3.907f)
                lineToRelative(6.73f, 3.839f)
                lineToRelative(0.022f, 6.755f)
                lineToRelative(-2.654f, -1.513f)
                lineToRelative(-0.011f, -3.701f)
                lineToRelative(-4.071f, -2.322f)
                lineToRelative(-4.05f, 2.367f)
                lineToRelative(0.011f, 3.698f)
                lineToRelative(-0.903f, 0.526f)
                lineToRelative(-1.739f, 1.118f)
                lineToRelative(-0.022f, -6.86f)
                close()
                moveToRelative(3.608f, 2.463f)
                lineToRelative(1.913f, 1.089f)
                lineToRelative(-1.906f, 1.11f)
                lineToRelative(-0.007f, -2.199f)
                close()
                moveToRelative(4.337f, 5.514f)
                lineToRelative(2.634f, -1.544f)
                lineToRelative(3.271f, 1.862f)
                lineToRelative(2.221f, -1.296f)
                lineToRelative(-0.013f, -2.571f)
                lineToRelative(-1.677f, -0.957f)
                lineToRelative(-0.01f, -3.054f)
                lineToRelative(4.355f, 2.485f)
                lineToRelative(0.001f, 5.611f)
                lineToRelative(-4.859f, 2.841f)
                lineToRelative(-5.923f, -3.377f)
                close()
                moveToRelative(-13.189f, 0.661f)
                lineTo(0f, 9.249f)
                lineToRelative(4.322f, -2.525f)
                lineToRelative(0.009f, 3.061f)
                lineToRelative(-1.675f, 0.979f)
                lineToRelative(0.013f, 2.57f)
                lineToRelative(2.234f, 1.274f)
                lineTo(15.098f, 8.66f)
                lineToRelative(0.009f, 3.062f)
                lineToRelative(-10.189f, 5.944f)
                lineToRelative(-4.889f, -2.789f)
                close()
            }
        }.build()
        return _Loopback!!
    }

@Suppress("ObjectPropertyName")
private var _Loopback: ImageVector? = null
