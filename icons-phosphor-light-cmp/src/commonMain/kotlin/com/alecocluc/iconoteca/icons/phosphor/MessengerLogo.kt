package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.MessengerLogo: ImageVector
    get() {
        if (_MessengerLogo != null) {
            return _MessengerLogo!!
        }
        _MessengerLogo = ImageVector.Builder(
            name = "MessengerLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180.24f, 107.76f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 8.48f)
                lineToRelative(-32f, 32f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, 0f)
                lineTo(112f, 120.49f)
                lineTo(84.24f, 148.24f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineToRelative(32f, -32f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 0f)
                lineTo(144f, 135.51f)
                lineToRelative(27.76f, -27.75f)
                arcTo(6f, 6f, 0f, false, true, 180.24f, 107.76f)
                close()
                moveTo(230f, 128f)
                arcTo(102f, 102f, 0f, false, true, 79.31f, 217.65f)
                lineTo(44.44f, 229.27f)
                arcToRelative(14f, 14f, 0f, false, true, -17.71f, -17.71f)
                lineToRelative(11.62f, -34.87f)
                arcTo(102f, 102f, 0f, true, true, 230f, 128f)
                close()
                moveToRelative(-12f, 0f)
                arcTo(90f, 90f, 0f, true, false, 50.08f, 173.06f)
                arcToRelative(6f, 6f, 0f, false, true, 0.5f, 4.91f)
                lineTo(38.12f, 215.35f)
                arcToRelative(2f, 2f, 0f, false, false, 2.53f, 2.53f)
                lineTo(78f, 205.42f)
                arcToRelative(6.2f, 6.2f, 0f, false, true, 1.9f, -0.31f)
                arcToRelative(6.09f, 6.09f, 0f, false, true, 3f, 0.81f)
                arcTo(90f, 90f, 0f, false, false, 218f, 128f)
                close()
            }
        }.build()
        return _MessengerLogo!!
    }

@Suppress("ObjectPropertyName")
private var _MessengerLogo: ImageVector? = null
