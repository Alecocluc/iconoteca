package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ChatCircle: ImageVector
    get() {
        if (_ChatCircle != null) {
            return _ChatCircle!!
        }
        _ChatCircle = ImageVector.Builder(
            name = "ChatCircle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 26f)
                arcTo(102f, 102f, 0f, false, false, 38.35f, 176.69f)
                lineTo(26.73f, 211.56f)
                arcToRelative(14f, 14f, 0f, false, false, 17.71f, 17.71f)
                lineToRelative(34.87f, -11.62f)
                arcTo(102f, 102f, 0f, true, false, 128f, 26f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(90f, 90f, 0f, false, true, -45.06f, -12.08f)
                arcToRelative(6.09f, 6.09f, 0f, false, false, -3f, -0.81f)
                arcToRelative(6.2f, 6.2f, 0f, false, false, -1.9f, 0.31f)
                lineTo(40.65f, 217.88f)
                arcToRelative(2f, 2f, 0f, false, true, -2.53f, -2.53f)
                lineTo(50.58f, 178f)
                arcToRelative(6f, 6f, 0f, false, false, -0.5f, -4.91f)
                arcTo(90f, 90f, 0f, true, true, 128f, 218f)
                close()
            }
        }.build()
        return _ChatCircle!!
    }

@Suppress("ObjectPropertyName")
private var _ChatCircle: ImageVector? = null
