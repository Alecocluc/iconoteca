package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.LightningSlash: ImageVector
    get() {
        if (_LightningSlash != null) {
            return _LightningSlash!!
        }
        _LightningSlash = ImageVector.Builder(
            name = "LightningSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(52.44f, 36f)
                arcTo(6f, 6f, 0f, false, false, 43.56f, 44f)
                lineTo(84.05f, 88.58f)
                lineTo(43.61f, 131.91f)
                arcToRelative(6f, 6f, 0f, false, false, 2.28f, 9.71f)
                lineToRelative(59.23f, 22.21f)
                lineToRelative(-15f, 75f)
                arcToRelative(6f, 6f, 0f, false, false, 3.14f, 6.52f)
                arcTo(6.07f, 6.07f, 0f, false, false, 96f, 246f)
                arcToRelative(6f, 6f, 0f, false, false, 4.39f, -1.91f)
                lineToRelative(63.34f, -67.87f)
                lineTo(203.56f, 220f)
                arcToRelative(6f, 6f, 0f, false, false, 8.88f, -8.08f)
                close()
                moveTo(106f, 220.46f)
                lineToRelative(11.85f, -59.28f)
                arcToRelative(6f, 6f, 0f, false, false, -3.77f, -6.8f)
                lineToRelative(-55.6f, -20.85f)
                lineToRelative(33.64f, -36f)
                lineToRelative(63.48f, 69.83f)
                close()
                moveToRelative(4f, -150.91f)
                arcToRelative(6f, 6f, 0f, false, true, -0.29f, -8.48f)
                lineToRelative(45.88f, -49.16f)
                arcToRelative(6f, 6f, 0f, false, true, 10.27f, 5.27f)
                lineToRelative(-15f, 75f)
                lineToRelative(59.23f, 22.21f)
                arcToRelative(6f, 6f, 0f, false, true, 2.28f, 9.71f)
                lineTo(190.08f, 148f)
                arcToRelative(6f, 6f, 0f, true, true, -8.77f, -8.19f)
                lineToRelative(16.18f, -17.33f)
                lineToRelative(-55.6f, -20.85f)
                arcToRelative(6f, 6f, 0f, false, true, -3.77f, -6.8f)
                lineTo(150f, 35.54f)
                lineTo(118.5f, 69.25f)
                arcTo(6f, 6f, 0f, false, true, 110f, 69.55f)
                close()
            }
        }.build()
        return _LightningSlash!!
    }

@Suppress("ObjectPropertyName")
private var _LightningSlash: ImageVector? = null
