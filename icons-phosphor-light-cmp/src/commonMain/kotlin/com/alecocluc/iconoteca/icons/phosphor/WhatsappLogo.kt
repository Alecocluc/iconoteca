package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.WhatsappLogo: ImageVector
    get() {
        if (_WhatsappLogo != null) {
            return _WhatsappLogo!!
        }
        _WhatsappLogo = ImageVector.Builder(
            name = "WhatsappLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(186.68f, 146.63f)
                lineToRelative(-32f, -16f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 0.38f)
                lineTo(133f, 141.46f)
                arcTo(42.49f, 42.49f, 0f, false, true, 114.54f, 123f)
                lineTo(125f, 107.33f)
                arcToRelative(6f, 6f, 0f, false, false, 0.38f, -6f)
                lineToRelative(-16f, -32f)
                arcTo(6f, 6f, 0f, false, false, 104f, 66f)
                arcToRelative(38f, 38f, 0f, false, false, -38f, 38f)
                arcToRelative(86.1f, 86.1f, 0f, false, false, 86f, 86f)
                arcToRelative(38f, 38f, 0f, false, false, 38f, -38f)
                arcTo(6f, 6f, 0f, false, false, 186.68f, 146.63f)
                close()
                moveTo(152f, 178f)
                arcToRelative(74.09f, 74.09f, 0f, false, true, -74f, -74f)
                arcToRelative(26f, 26f, 0f, false, true, 22.42f, -25.75f)
                lineToRelative(12.66f, 25.32f)
                lineToRelative(-10.39f, 15.58f)
                arcToRelative(6f, 6f, 0f, false, false, -0.54f, 5.63f)
                arcToRelative(54.43f, 54.43f, 0f, false, false, 29.07f, 29.07f)
                arcToRelative(6f, 6f, 0f, false, false, 5.63f, -0.54f)
                lineToRelative(15.58f, -10.39f)
                lineToRelative(25.32f, 12.66f)
                arcTo(26f, 26f, 0f, false, true, 152f, 178f)
                close()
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
        return _WhatsappLogo!!
    }

@Suppress("ObjectPropertyName")
private var _WhatsappLogo: ImageVector? = null
