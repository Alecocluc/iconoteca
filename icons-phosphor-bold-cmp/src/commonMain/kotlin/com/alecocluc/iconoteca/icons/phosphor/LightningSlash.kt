package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.LightningSlash: ImageVector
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
                moveTo(56.88f, 31.93f)
                arcTo(12f, 12f, 0f, true, false, 39.12f, 48.07f)
                lineTo(75.9f, 88.52f)
                lineTo(39.23f, 127.81f)
                arcToRelative(12f, 12f, 0f, false, false, 4.56f, 19.43f)
                lineToRelative(54.44f, 20.41f)
                lineToRelative(-14f, 70f)
                arcToRelative(12f, 12f, 0f, false, false, 20.54f, 10.54f)
                lineToRelative(58.9f, -63.11f)
                lineToRelative(35.45f, 39f)
                arcToRelative(12f, 12f, 0f, false, false, 17.76f, -16.14f)
                close()
                moveToRelative(59.17f, 169f)
                lineToRelative(7.72f, -38.58f)
                arcToRelative(12f, 12f, 0f, false, false, -7.56f, -13.59f)
                lineTo(69f, 131.07f)
                lineToRelative(23.07f, -24.73f)
                lineToRelative(55.38f, 60.92f)
                close()
                moveTo(111.41f, 68.06f)
                arcToRelative(12f, 12f, 0f, false, true, -0.59f, -17f)
                lineTo(151.23f, 7.81f)
                arcToRelative(12f, 12f, 0f, false, true, 20.54f, 10.54f)
                lineToRelative(-14f, 70f)
                lineToRelative(54.44f, 20.41f)
                arcToRelative(12f, 12f, 0f, false, true, 4.56f, 19.43f)
                lineToRelative(-16.82f, 18f)
                arcToRelative(12f, 12f, 0f, false, true, -17.55f, -16.37f)
                lineToRelative(4.58f, -4.91f)
                lineToRelative(-47.19f, -17.69f)
                arcToRelative(12f, 12f, 0f, false, true, -7.56f, -13.59f)
                lineTo(140f, 55.07f)
                lineTo(128.37f, 67.48f)
                arcTo(12f, 12f, 0f, false, true, 111.41f, 68.06f)
                close()
            }
        }.build()
        return _LightningSlash!!
    }

@Suppress("ObjectPropertyName")
private var _LightningSlash: ImageVector? = null
